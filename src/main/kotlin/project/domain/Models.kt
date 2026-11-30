package project.domain

import java.time.Instant
import java.util.UUID

// Milestone 1 — Domain model
// Concepts: value class, enum with properties, sealed interface, data class + copy

/** Type-safe ID: you can't accidentally pass a String that isn't a JobId. */
@JvmInline
value class JobId(val value: String) {
    override fun toString() = value

    companion object {
        fun random() = JobId("job-" + UUID.randomUUID().toString().take(8))
    }
}

enum class Preset(val width: Int, val height: Int, val bitrateKbps: Int) {
    MOBILE_480P(854, 480, 1_200),
    HD_720P(1280, 720, 3_000),
    FHD_1080P(1920, 1080, 6_000),
    UHD_4K(3840, 2160, 16_000);

    /** Simulated cost: bigger outputs take more "work units" to transcode. */
    val workUnits: Int get() = bitrateKbps / 1_000 + 1
}

/** Every state a job can be in. `when (status)` over this is checked by the compiler. */
sealed interface JobStatus {
    data object Queued : JobStatus
    data class Running(val progress: Int) : JobStatus
    data class Completed(val outputUri: String) : JobStatus
    data class Failed(val reason: String) : JobStatus
    data object Cancelled : JobStatus

    val isTerminal: Boolean
        get() = this is Completed || this is Failed || this is Cancelled

    /** A short label, handy for grouping and printing. */
    val label: String
        get() = when (this) {
            Queued -> "QUEUED"
            is Running -> "RUNNING"
            is Completed -> "COMPLETED"
            is Failed -> "FAILED"
            Cancelled -> "CANCELLED"
        }
}

data class Job(
    val id: JobId,
    val inputUri: String,
    val preset: Preset,
    val priority: Int,
    val status: JobStatus = JobStatus.Queued,
    val createdAt: Instant,
    val updatedAt: Instant = createdAt,
)

/** What a client sends to create a job (raw, unvalidated input). */
data class CreateJobRequest(
    val inputUri: String,
    val preset: String,
    val priority: Int = 5,
)
