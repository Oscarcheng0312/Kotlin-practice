package project

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import project.domain.*
import project.repository.InMemoryJobRepository
import project.service.JobService
import project.worker.Transcoder
import project.worker.TranscodeWorkerPool

// Milestone 6 — Wiring everything together
// Run with:  ./gradlew run      (or click ▶ next to main)

fun main() = runBlocking {
    // --- manual dependency injection ("composition root") ---
    val repository = InMemoryJobRepository()
    val queue = Channel<JobId>(capacity = Channel.UNLIMITED)
    val service = JobService(repository, queue)

    // A fake transcoder that fails on corrupted inputs
    val transcoder = Transcoder { job, step ->
        if ("corrupt" in job.inputUri && step == 2) error("decoder error: invalid NAL unit")
    }
    val pool = TranscodeWorkerPool(repository, queue, workerCount = 2, stepDelayMs = 80, transcoder = transcoder)

    // Subscribe to events (only print terminal ones to keep output short)
    val listener = pool.events
        .filter { it.status.isTerminal }
        .onEach { println("📣 ${it.jobId} -> ${it.status}") }
        .launchIn(this)

    val workers = pool.start(this)

    // --- submit some jobs ---
    val requests = listOf(
        CreateJobRequest("s3://input/keynote.mov", "fhd_1080p", priority = 8),
        CreateJobRequest("s3://input/trailer.mov", "UHD_4K", priority = 10),
        CreateJobRequest("s3://input/corrupt.mov", "HD_720P"),
        CreateJobRequest("s3://input/podcast.mov", "MOBILE_480P", priority = 2),
        CreateJobRequest("ftp://bad/input.mov", "8K", priority = 99),   // invalid on purpose
    )

    val submitted = requests.mapNotNull { req ->
        when (val outcome = service.submit(req)) {
            is Outcome.Ok -> outcome.value.also { println("✅ submitted ${it.id} (${it.preset})") }
            is Outcome.Err -> null.also { println("❌ rejected: ${outcome.error.message}") }
        }
    }

    // Cancel the low-priority one right away
    submitted.lastOrNull()?.let { job ->
        println("🛑 cancel ${job.id}: ${service.cancel(job.id).let { if (it is Outcome.Ok) "ok" else "failed" }}")
    }

    // --- wait until all jobs are in a terminal state (with a safety timeout) ---
    withTimeout(30_000) {
        while (service.list().any { !it.status.isTerminal }) delay(50)
    }

    println("\n=== Final report ===")
    service.list().forEach { println("${it.id}  prio=${it.priority}  ${it.preset.name.padEnd(12)} ${it.status}") }
    println("stats: ${service.stats()}")

    // --- graceful shutdown ---
    queue.close()
    workers.join()
    listener.cancel()
}
