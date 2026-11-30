package exercises.e08

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// =====================================================================
// EXERCISES 08 — Coroutines  (after lessons/L08_Coroutines.kt)
// The tests use `runTest`, which runs on VIRTUAL time: delay(1000) finishes
// instantly, but the test can still check that "1000ms" passed. That's how
// the tests verify you actually ran things concurrently.
// Check: ./gradlew test --tests "exercises.E08*"
// =====================================================================

// 1. Call fetch(id) for every id CONCURRENTLY and return results in the same order.
//    If each fetch takes 1s, fetching 3 ids must take ~1s total, not 3s.
//    Hint: coroutineScope { ids.map { async { ... } }.awaitAll() }
suspend fun fetchAll(ids: List<Int>, fetch: suspend (Int) -> String): List<String> = TODO()

// 2. Run fetch(); if it takes longer than timeoutMs, return "timeout".
//    Hint: withTimeoutOrNull
suspend fun fetchWithTimeout(timeoutMs: Long, fetch: suspend () -> String): String = TODO()

// 3. Retry `block` up to `times` attempts in total. Wait initialDelayMs after the 1st
//    failure, then double the wait each time (100, 200, 400...). If the last attempt
//    fails, throw its exception.
//    ⚠️ Never swallow CancellationException — rethrow it.
suspend fun <T> retry(times: Int, initialDelayMs: Long = 100, block: suspend () -> T): T = TODO()

// 4. A Flow emitting from, from-1, ..., 0 with a 1s delay BETWEEN emissions
//    (no delay after the final 0). countdown(3) takes 3s and emits [3, 2, 1, 0].
fun countdown(from: Int): Flow<Int> = TODO()

// 5. Producer/consumer: one coroutine sends all numbers into a Channel, then closes it;
//    `workers` coroutines each read from the channel and sum what they receive;
//    return the total of all partial sums.
suspend fun parallelSum(numbers: List<Int>, workers: Int): Long = TODO()

// 6. Run all sources concurrently. Return the first non-failing result in LIST
//    ORDER (a source "fails" if it throws). Null if every source fails.
//    ⚠️ One failing source must NOT cancel the others. Think: where do you catch?
suspend fun firstSuccessful(sources: List<suspend () -> String>): String? = TODO()
