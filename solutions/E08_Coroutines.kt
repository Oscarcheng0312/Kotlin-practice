package exercises.e08

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

suspend fun fetchAll(ids: List<Int>, fetch: suspend (Int) -> String): List<String> = coroutineScope {
    ids.map { id -> async { fetch(id) } }.awaitAll()
}

suspend fun fetchWithTimeout(timeoutMs: Long, fetch: suspend () -> String): String =
    withTimeoutOrNull(timeoutMs) { fetch() } ?: "timeout"

suspend fun <T> retry(times: Int, initialDelayMs: Long = 100, block: suspend () -> T): T {
    var delayMs = initialDelayMs
    repeat(times - 1) {
        try {
            return block()
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            delay(delayMs)
            delayMs *= 2
        }
    }
    return block()   // last attempt: let the exception propagate
}

fun countdown(from: Int): Flow<Int> = flow {
    for (i in from downTo 0) {
        emit(i)
        if (i > 0) delay(1000)
    }
}

suspend fun parallelSum(numbers: List<Int>, workers: Int): Long = coroutineScope {
    val channel = Channel<Int>()
    launch {
        numbers.forEach { channel.send(it) }
        channel.close()
    }
    val partials = List(workers) {
        async {
            var sum = 0L
            for (n in channel) sum += n
            sum
        }
    }
    partials.awaitAll().sum()
}

suspend fun firstSuccessful(sources: List<suspend () -> String>): String? = coroutineScope {
    val results = sources.map { src -> async { runCatching { src() }.getOrNull() } }
    results.awaitAll().firstOrNull { it != null }
}
