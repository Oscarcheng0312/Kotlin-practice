// =====================================================================
// LESSON 05 — Sealed types, exhaustive `when`, and error handling
// This is how idiomatic Kotlin backends model state and failures.
// =====================================================================
package lessons.l05

// ---------------------------------------------------------------------
// 1. Sealed interfaces/classes: a CLOSED set of subtypes
// ---------------------------------------------------------------------
// The compiler knows every possible subtype, so `when` can be exhaustive
// (no `else` needed). Add a new subtype → every `when` that forgot to
// handle it becomes a COMPILE error. That's a huge safety net.
sealed interface PaymentResult {
    data class Success(val transactionId: String) : PaymentResult
    data class Declined(val reason: String) : PaymentResult
    data object NetworkError : PaymentResult        // `data object` = singleton with nice toString
}

fun charge(amount: Int): PaymentResult = when {
    amount <= 0 -> PaymentResult.Declined("invalid amount")
    amount > 1000 -> PaymentResult.NetworkError
    else -> PaymentResult.Success("tx-$amount")
}

fun handle(result: PaymentResult): String = when (result) {
    is PaymentResult.Success -> "OK ${result.transactionId}"  // smart cast
    is PaymentResult.Declined -> "Declined: ${result.reason}"
    PaymentResult.NetworkError -> "Retry later"
    // no else branch needed — exhaustive!
}

// A state machine example (you'll reuse this idea in the capstone project)
sealed class JobState {
    data object Queued : JobState()
    data class Running(val progress: Int) : JobState()
    data class Completed(val outputUri: String) : JobState()
    data class Failed(val error: String) : JobState()
}

fun JobState.isTerminal(): Boolean = this is JobState.Completed || this is JobState.Failed

// ---------------------------------------------------------------------
// 2. Exceptions — Kotlin has NO checked exceptions
// ---------------------------------------------------------------------
// You never need `throws IOException`. `try` is also an expression.
fun parsePort(s: String): Int {
    val port = try {
        s.toInt()
    } catch (e: NumberFormatException) {
        -1
    } finally {
        // runs always
    }
    return port
}

// Custom exceptions
class ValidationException(message: String) : RuntimeException(message)

fun validateName(name: String) {
    if (name.isBlank()) throw ValidationException("name must not be blank")
}

// `require` → IllegalArgumentException (bad input)
// `check`   → IllegalStateException   (bad state)
// `error()` → IllegalStateException with message, returns Nothing
fun withdraw(balance: Int, amount: Int): Int {
    require(amount > 0) { "amount must be positive, was $amount" }
    check(balance >= amount) { "insufficient funds" }
    return balance - amount
}

// ---------------------------------------------------------------------
// 3. The Result type & runCatching
// ---------------------------------------------------------------------
fun fetchConfig(key: String): Result<String> = runCatching {
    if (key == "missing") error("no config for $key")
    "value-of-$key"
}

// ---------------------------------------------------------------------
// 4. The `Nothing` type
// ---------------------------------------------------------------------
// A function that never returns (always throws) has type Nothing.
// Nothing is a subtype of every type, so it fits anywhere:
fun fail(msg: String): Nothing = throw IllegalStateException(msg)
// val x: String = nullableValue ?: fail("missing")   ← compiles

fun main() {
    listOf(50, 0, 5000).map(::charge).forEach { println(handle(it)) }

    val states = listOf(JobState.Queued, JobState.Running(40), JobState.Completed("s3://out/a.mp4"))
    states.forEach { println("$it terminal=${it.isTerminal()}") }

    println(parsePort("8080"))
    println(parsePort("abc"))

    try {
        validateName("  ")
    } catch (e: ValidationException) {
        println("validation failed: ${e.message}")
    }

    println(runCatching { withdraw(10, 50) }.exceptionOrNull())

    val ok = fetchConfig("db.url")
    val bad = fetchConfig("missing")
    println(ok.getOrNull())
    println(bad.getOrElse { "default" })
    bad.onFailure { println("failed: ${it.message}") }
       .onSuccess { println("never printed") }

    val upper = ok.map { it.uppercase() }.getOrThrow()
    println(upper)
}

// RULE OF THUMB in backend code:
//   - Expected business outcomes (declined, not found, invalid) → sealed types
//   - Truly unexpected problems (bugs, infra down) → exceptions
//
// NEXT: exercises/E05_Sealed.kt
