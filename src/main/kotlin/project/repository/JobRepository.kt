package project.repository

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import project.domain.Job
import project.domain.JobId

// Milestone 3 — Repository layer
// Concepts: interfaces, suspend functions, Mutex (coroutine-friendly lock),
//           exposing read-only collections

/**
 * Storage abstraction. In production this might be DynamoDB; the service
 * doesn't care, which makes it trivial to test with the in-memory version.
 */
interface JobRepository {
    suspend fun save(job: Job)
    suspend fun findById(id: JobId): Job?
    suspend fun findAll(): List<Job>

    /** Atomically read-modify-write a job. Returns the updated job, or null if missing. */
    suspend fun update(id: JobId, transform: (Job) -> Job): Job?
}

class InMemoryJobRepository : JobRepository {
    private val jobs = mutableMapOf<JobId, Job>()   // private + mutable
    private val mutex = Mutex()                     // like `synchronized`, but suspends instead of blocking

    override suspend fun save(job: Job) = mutex.withLock { jobs[job.id] = job }

    override suspend fun findById(id: JobId): Job? = mutex.withLock { jobs[id] }

    override suspend fun findAll(): List<Job> = mutex.withLock { jobs.values.toList() } // a copy: read-only snapshot

    override suspend fun update(id: JobId, transform: (Job) -> Job): Job? = mutex.withLock {
        val current = jobs[id] ?: return@withLock null   // labeled return: exits only the lambda
        transform(current).also { jobs[id] = it }
    }
}
