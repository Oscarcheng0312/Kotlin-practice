// =====================================================================
// LESSON 08 — Coroutines (async/concurrent code)
// Backend services spend most of their time WAITING (DB, HTTP, S3...).
// Coroutines let you write that waiting code sequentially without
// blocking threads — like Java virtual threads, but with structured
// concurrency and cancellation built in.
// =====================================================================
package lessons.l08

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlin.system.measureTimeMillis

// ---------------------------------------------------------------------
// 1. suspend functions — can pause without blocking the thread
// ---------------------------------------------------------------------
// `delay` is the non-blocking version of Thread.sleep.
// A suspend function can only be called from another suspend function
// or from a coroutine builder (runBlocking, launch, async).
suspend fun fetchUser(id: Int): String {
    delay(300)              // pretend this is a network call
    return "user-$id"
}

suspend fun fetchOrders(userId: String): List<String> {
    delay(300)
    return listOf("$userId-order1", "$userId-order2")
}

// ---------------------------------------------------------------------
// 2. Sequential by default (reads like blocking code!)
// ---------------------------------------------------------------------
suspend fun sequential() {
    val time = measureTimeMillis {
        val user = fetchUser(1)
        val orders = fetchOrders(user)
        println("  $user has $orders")
    }
    println("  sequential took ~${time}ms")   // ~600ms
}

// ---------------------------------------------------------------------
// 3. Concurrent with async/await
// ---------------------------------------------------------------------
// coroutineScope { } creates a child scope. It waits for all children,
// and if one fails, the others are cancelled  → "structured concurrency".
suspend fun concurrent() = coroutineScope {
    val time = measureTimeMillis {
        val a = async { fetchUser(1) }     // starts immediately
        val b = async { fetchUser(2) }
        println("  ${a.await()} and ${b.await()}")
    }
    println("  concurrent took ~${time}ms")   // ~300ms

    // Fan-out over a list:
    val users = (1..5).map { id -> async { fetchUser(id) } }.awaitAll()
    println("  fetched ${users.size} users concurrently")
}

// ---------------------------------------------------------------------
// 4. launch — fire-and-forget job (returns a Job, not a value)
// ---------------------------------------------------------------------
suspend fun launchAndCancel() = coroutineScope {
    val job = launch {
        repeat(10) { i ->
            println("  working $i...")
            delay(100)
        }
    }
    delay(350)
    job.cancel()                 // cooperative cancellation (delay checks for it)
    job.join()
    println("  job cancelled")

    // Timeouts
    val result = withTimeoutOrNull(200) { fetchUser(9) }   // takes 300ms → null
    println("  timeout result = $result")
}

// ---------------------------------------------------------------------
// 5. Dispatchers — which threads run the coroutine
// ---------------------------------------------------------------------
//   Dispatchers.Default  → CPU-heavy work (thread pool = #cores)
//   Dispatchers.IO       → blocking I/O (JDBC, legacy blocking SDK calls)
suspend fun readFileBlocking(): String = withContext(Dispatchers.IO) {
    Thread.sleep(50)           // a BLOCKING call is OK on IO dispatcher
    "file contents"
}

// ---------------------------------------------------------------------
// 6. Error handling
// ---------------------------------------------------------------------
// ⚠️ GOTCHA: in structured concurrency, a failing child CANCELS ITS PARENT
// scope — even if you wrap `await()` in try/catch, the exception still
// propagates out of `coroutineScope`. So catch AROUND the scope:
suspend fun errors() {
    try {
        coroutineScope {
            val ok = async { delay(100); "never used" }
            val bad = async<String> { delay(50); throw IllegalStateException("boom") }
            println(ok.await() + bad.await())
        }
    } catch (e: IllegalStateException) {
        println("  caught ${e.message} (and the sibling `ok` was cancelled too)")
    }

    // If you want independent children (one failing doesn't cancel the others),
    // use supervisorScope:
    supervisorScope {
        val a = async { delay(50); throw IllegalStateException("a failed") }
        val b = async { delay(100); "b finished" }
        println("  a: ${runCatching { a.await() }.exceptionOrNull()?.message}")
        println("  b: ${b.await()}")
    }
}

// ---------------------------------------------------------------------
// 7. Flow — an async stream of values (like a reactive Publisher)
// ---------------------------------------------------------------------
fun progress(jobId: String): Flow<Int> = flow {
    for (p in 0..100 step 25) {
        delay(50)
        emit(p)
    }
}

// ---------------------------------------------------------------------
// 8. Channel — a coroutine-friendly BlockingQueue (producer/consumer)
// ---------------------------------------------------------------------
suspend fun producerConsumer() = coroutineScope {
    val channel = Channel<Int>(capacity = 10)
    launch {
        for (i in 1..5) channel.send(i)
        channel.close()
    }
    // Two workers consuming from the same channel
    val workers = List(2) { w ->
        launch {
            for (item in channel) {
                println("  worker-$w got $item")
                delay(20)   // simulate work so both workers get items
            }
        }
    }
    workers.joinAll()
}

// runBlocking bridges normal code → coroutine world.
// Use it in main() and tests, NOT inside server request handlers.
fun main() = runBlocking {
    println("1. sequential"); sequential()
    println("2. concurrent"); concurrent()
    println("3. launch/cancel"); launchAndCancel()
    println("4. IO dispatcher: ${readFileBlocking()}")
    println("5. errors"); errors()
    println("6. flow")
    progress("job-1")
        .filter { it > 0 }
        .map { "$it%" }
        .collect { println("  progress $it") }
    println("7. channel"); producerConsumer()
}

// Java mental model:
//   CompletableFuture.supplyAsync(...)  →  async { ... }
//   future.get()                        →  deferred.await()
//   ExecutorService.submit(runnable)    →  launch { ... }
//   Thread.sleep                        →  delay   (non-blocking)
//   BlockingQueue                       →  Channel
//
// NEXT: exercises/E08_Coroutines.kt
