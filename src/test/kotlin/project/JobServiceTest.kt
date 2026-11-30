package project

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.test.runTest
import project.domain.*
import project.repository.InMemoryJobRepository
import project.service.JobService
import java.time.Instant
import kotlin.test.*

class JobServiceTest {
    private val repository = InMemoryJobRepository()
    private val queue = Channel<JobId>(Channel.UNLIMITED)
    private var nextId = 0
    private val service = JobService(
        repository,
        queue,
        clock = { Instant.parse("2026-01-01T00:00:00Z") },
        idGenerator = { JobId("job-${++nextId}") },
    )

    @Test fun `valid request is saved and queued`() = runTest {
        val outcome = service.submit(CreateJobRequest("s3://in/a.mov", "hd_720p", priority = 7))

        val job = assertIs<Outcome.Ok<Job>>(outcome).value
        assertEquals(JobId("job-1"), job.id)
        assertEquals(Preset.HD_720P, job.preset)
        assertEquals(JobStatus.Queued, job.status)
        assertEquals(job, repository.findById(job.id))
        assertEquals(job.id, queue.tryReceive().getOrNull())
    }

    @Test fun `invalid request reports every problem`() = runTest {
        val outcome = service.submit(CreateJobRequest("http://x", "8K", priority = 0))

        val error = assertIs<JobError.Validation>(assertIs<Outcome.Err>(outcome).error)
        assertEquals(3, error.problems.size)
        assertTrue(repository.findAll().isEmpty())
        assertTrue(queue.tryReceive().isFailure, "nothing should be queued")
    }

    @Test fun `get unknown job returns NotFound`() = runTest {
        val outcome = service.get(JobId("nope"))
        assertEquals(Outcome.Err(JobError.NotFound(JobId("nope"))), outcome)
    }

    @Test fun `list sorts by priority and filters by status`() = runTest {
        service.submit(CreateJobRequest("s3://in/low.mov", "HD_720P", priority = 1))
        service.submit(CreateJobRequest("s3://in/high.mov", "HD_720P", priority = 9))
        val toCancel = service.submit(CreateJobRequest("s3://in/mid.mov", "HD_720P", priority = 5)).getOrThrow()
        service.cancel(toCancel.id)

        assertEquals(listOf(9, 5, 1), service.list().map { it.priority })
        assertEquals(listOf(toCancel.id), service.list(status = "cancelled").map { it.id })
        assertEquals(mapOf("QUEUED" to 2, "CANCELLED" to 1), service.stats())
    }

    @Test fun `cannot cancel a finished job`() = runTest {
        val job = service.submit(CreateJobRequest("s3://in/a.mov", "HD_720P")).getOrThrow()
        repository.update(job.id) { it.copy(status = JobStatus.Completed("s3://out/a.mp4")) }

        val outcome = service.cancel(job.id)

        val error = assertIs<JobError.InvalidTransition>(assertIs<Outcome.Err>(outcome).error)
        assertEquals("cannot cancel job job-1 in state COMPLETED", error.message)
    }
}
