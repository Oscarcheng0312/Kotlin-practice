package project.service

import kotlinx.coroutines.channels.Channel
import project.domain.*
import project.repository.JobRepository
import java.time.Instant

// Milestone 4 — Service layer (business rules)
// Concepts: constructor dependency injection, validation with buildList,
//           returning Outcome instead of throwing, exhaustive when,
//           function types as dependencies (clock, idGenerator) for testability

class JobService(
    private val repository: JobRepository,
    private val queue: Channel<JobId>,
    private val clock: () -> Instant = Instant::now,
    private val idGenerator: () -> JobId = JobId::random,
) {
    suspend fun submit(request: CreateJobRequest): Outcome<Job> {
        val preset = Preset.entries.firstOrNull { it.name.equals(request.preset, ignoreCase = true) }

        val problems = buildList {
            if (!request.inputUri.startsWith("s3://")) add("inputUri must start with s3://")
            if (preset == null) add("unknown preset '${request.preset}'")
            if (request.priority !in 1..10) add("priority must be in 1..10")
        }
        if (problems.isNotEmpty() || preset == null) {
            return Outcome.Err(JobError.Validation(problems))
        }

        val job = Job(
            id = idGenerator(),
            inputUri = request.inputUri,
            preset = preset,                 // smart-cast to Preset (non-null) by the check above
            priority = request.priority,
            createdAt = clock(),
        )
        repository.save(job)
        queue.send(job.id)
        return Outcome.Ok(job)
    }

    suspend fun get(id: JobId): Outcome<Job> =
        repository.findById(id)?.let { Outcome.Ok(it) } ?: Outcome.Err(JobError.NotFound(id))

    suspend fun list(status: String? = null): List<Job> =
        repository.findAll()
            .filter { status == null || it.status.label.equals(status, ignoreCase = true) }
            .sortedWith(compareByDescending<Job> { it.priority }.thenBy { it.createdAt })

    suspend fun cancel(id: JobId): Outcome<Job> {
        val job = repository.findById(id) ?: return Outcome.Err(JobError.NotFound(id))
        if (job.status.isTerminal) {
            return Outcome.Err(JobError.InvalidTransition(id, job.status, "cancel"))
        }
        val updated = repository.update(id) { it.copy(status = JobStatus.Cancelled, updatedAt = clock()) }
        return updated?.let { Outcome.Ok(it) } ?: Outcome.Err(JobError.NotFound(id))
    }

    /** status label -> count, e.g. {COMPLETED=3, FAILED=1} */
    suspend fun stats(): Map<String, Int> = repository.findAll().groupingBy { it.status.label }.eachCount()
}
