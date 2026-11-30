package exercises

import exercises.e08.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import kotlin.test.*

class E08CoroutinesTest {
    @Test fun fetchAllRunsConcurrently() = runTest {
        val result = fetchAll(listOf(1, 2, 3)) { id -> delay(1000); "item-$id" }
        assertEquals(listOf("item-1", "item-2", "item-3"), result)
        assertEquals(1000, currentTime, "should take 1s of virtual time, not 3s")
    }

    @Test fun fetchWithTimeout() = runTest {
        assertEquals("fast", fetchWithTimeout(500) { delay(100); "fast" })
        assertEquals("timeout", fetchWithTimeout(500) { delay(1000); "slow" })
    }

    @Test fun retrySucceedsAfterFailures() = runTest {
        var attempts = 0
        val result = retry(times = 4) {
            attempts++
            if (attempts < 3) throw RuntimeException("flaky") else "ok"
        }
        assertEquals("ok", result)
        assertEquals(3, attempts)
        assertEquals(100 + 200, currentTime, "should back off 100ms then 200ms")
    }

    @Test fun retryGivesUp() = runTest {
        var attempts = 0
        val e = assertFailsWith<IllegalStateException> {
            retry(times = 3) { attempts++; error("down #$attempts") }
        }
        assertEquals("down #3", e.message)
        assertEquals(3, attempts)
    }

    @Test fun countdown() = runTest {
        assertEquals(listOf(3, 2, 1, 0), countdown(3).toList())
        assertEquals(3000, currentTime)
    }

    @Test fun parallelSum() = runTest {
        assertEquals(5050, parallelSum((1..100).toList(), workers = 4))
        assertEquals(0, parallelSum(emptyList(), workers = 2))
    }

    @Test fun firstSuccessful() = runTest {
        val result = firstSuccessful(listOf(
            { delay(10); throw RuntimeException("primary down") },
            { delay(500); "replica-1" },
            { delay(100); "replica-2" },
        ))
        assertEquals("replica-1", result)
        assertNull(firstSuccessful(listOf({ error("x") })))
    }
}
