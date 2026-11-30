package project.domain

// Milestone 2 — Modelling failures as values
// Concepts: generic sealed types, variance (`out`), Nothing, inline higher-order functions

/** Expected business failures. Unexpected ones (bugs, infra) stay as exceptions. */
sealed interface JobError {
    data class Validation(val problems: List<String>) : JobError
    data class NotFound(val id: JobId) : JobError
    data class InvalidTransition(val id: JobId, val from: JobStatus, val action: String) : JobError

    val message: String
        get() = when (this) {
            is Validation -> "invalid request: ${problems.joinToString("; ")}"
            is NotFound -> "job $id not found"
            is InvalidTransition -> "cannot $action job $id in state ${from.label}"
        }
}

/** Either a value or a JobError. `out T` lets Outcome<Job> be used as Outcome<Any>. */
sealed interface Outcome<out T> {
    data class Ok<T>(val value: T) : Outcome<T>
    data class Err(val error: JobError) : Outcome<Nothing>
}

inline fun <T, R> Outcome<T>.map(transform: (T) -> R): Outcome<R> = when (this) {
    is Outcome.Ok -> Outcome.Ok(transform(value))
    is Outcome.Err -> this
}

fun <T> Outcome<T>.getOrNull(): T? = (this as? Outcome.Ok)?.value

fun <T> Outcome<T>.getOrThrow(): T = when (this) {
    is Outcome.Ok -> value
    is Outcome.Err -> throw IllegalStateException(error.message)
}
