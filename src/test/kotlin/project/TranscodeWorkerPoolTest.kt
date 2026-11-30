package project

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import project.domain.*
import project.repository.InMemoryJobRepository
import project.service.JobService
import project.worker.JobEvent
import project.worker.Transcoder
import project.worker.TranscodeWorkerPool
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlin.test.*

class TranscodeWorkerPoolTest {
    private val repository = InMemoryJobRepository()
    private val queue = Channel<JobId>(Channel.UNLIMITED)
    private val service = JobService(repository, queue)

    private fun pool(workers: Int, transcoder: Transcoder = Transcoder { _, _ -> }) =
        TranscodeWorkerPool(repository, queue, workerCount = workers, stepDelayMs = 100, transcoder = transcoder)

    @Test fun `jobs complete and emit progress events`() = runTest {
        val pool = pool(workers = 1)
        val events = mutableListOf<JobEvent>()
        val collector = launch { pool.events.toList(events) }
        val workers = pool.start(this)

        val job = service.submit(CreateJobRequest("s3://in/a.mov", "HD_720P")).getOrThrow()  // 4 work units
        queue.close()
        workers.join()
        collector.cancel()

        val final = service.get(job.id).getOrThrow()
        assertIs<JobStatus.Completed>(final.status)
        assertEquals(
            listOf(25, 50, 75, 100),
            events.mapNotNull { (it.status as? JobStatus.Running)?.progress },
        )
        assertIs<JobStatus.Completed>(events.last().status)
    }

    @Test fun `multiple workers process jobs in parallel`() = runTest {
        val workers = pool(workers = 3).start(this)
        repeat(3) { service.submit(CreateJobRequest("s3://in/$it.mov", "HD_720P")) }  // 4 steps * 100ms each
        queue.close()
        workers.join()

        assertEquals(400, currentTime, "3 jobs on 3 workers should take as long as 1 job")
        assertEquals(mapOf("COMPLETED" to 3), service.stats())
    }

    @Test fun `transcoder failure marks the job failed`() = runTest {
        val workers = pool(workers = 1, transcoder = { _, step -> if (step == 2) error("decoder crashed") }).start(this)
        val job = service.submit(CreateJobRequest("s3://in/bad.mov", "HD_720P")).getOrThrow()
        queue.close()
        workers.join()

        assertEquals(JobStatus.Failed("decoder crashed"), service.get(job.id).getOrThrow().status)
    }

    @Test fun `cancelled job is skipped`() = runTest {
        val job = service.submit(CreateJobRequest("s3://in/a.mov", "HD_720P")).getOrThrow()
        service.cancel(job.id)
        val workers = pool(workers = 1).start(this)
        queue.close()
        workers.join()
        advanceUntilIdle()

        assertEquals(JobStatus.Cancelled, service.get(job.id).getOrThrow().status)
        assertEquals(0, currentTime)
    }
}
