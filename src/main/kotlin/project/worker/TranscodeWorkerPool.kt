package project.worker

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import project.domain.Job
import project.domain.JobId
import project.domain.JobStatus
import project.repository.JobRepository
import java.time.Instant

// Milestone 5 — Concurrent workers
// Concepts: CoroutineScope, launch, Channel fan-out, SharedFlow for events,
//           cooperative cancellation, CancellationException handling

/** Events other parts of the system can subscribe to (metrics, notifications...). */
data class JobEvent(val jobId: JobId, val status: JobStatus)

/** Abstraction over the actual transcoder so tests can make it fail on demand. */
fun interface Transcoder {
    /** Do one unit of work for the job. Throw to signal failure. */
    suspend fun step(job: Job, stepIndex: Int)
}

class TranscodeWorkerPool(
    private val repository: JobRepository,
    private val queue: ReceiveChannel<JobId>,
    private val workerCount: Int = 3,
    private val stepDelayMs: Long = 100,
    private val transcoder: Transcoder = Transcoder { _, _ -> },
    private val clock: () -> Instant = Instant::now,
) {
    private val _events = MutableSharedFlow<JobEvent>(extraBufferCapacity = 1_000)
    val events: SharedFlow<JobEvent> = _events.asSharedFlow()   // expose read-only

    /** Starts the workers in the given scope. Cancel the returned Job to stop them. */
    fun start(scope: CoroutineScope): kotlinx.coroutines.Job = scope.launch {
        repeat(workerCount) { workerIndex ->
            launch(CoroutineName("worker-$workerIndex")) {
                for (jobId in queue) {        // suspends until a job arrives; ends when channel closes
                    process(jobId)
                }
            }
        }
    }

    private suspend fun process(id: JobId) {
        val job = repository.findById(id) ?: return
        if (job.status != JobStatus.Queued) return       // e.g. cancelled while waiting in queue

        try {
            val steps = job.preset.workUnits
            for (step in 1..steps) {
                transcoder.step(job, step)
                delay(stepDelayMs)
                val progress = step * 100 / steps
                // Stop if someone cancelled the job mid-flight
                val updated = transition(id) { current ->
                    if (current.status is JobStatus.Running || current.status == JobStatus.Queued) {
                        JobStatus.Running(progress)
                    } else current.status
                }
                if (updated?.status !is JobStatus.Running) return
            }
            transition(id) { JobStatus.Completed("s3://output/${id}/${job.preset.name.lowercase()}.mp4") }
        } catch (e: CancellationException) {
            throw e                                       // never swallow cancellation!
        } catch (e: Exception) {
            transition(id) { JobStatus.Failed(e.message ?: e::class.simpleName ?: "unknown error") }
        }
    }

    private suspend fun transition(id: JobId, next: (Job) -> JobStatus): Job? {
        val updated = repository.update(id) { it.copy(status = next(it), updatedAt = clock()) }
        updated?.let { _events.emit(JobEvent(it.id, it.status)) }
        return updated
    }
}
