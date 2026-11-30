package exercises

import exercises.e07.*
import kotlin.test.*

class E07GenericsTest {
    @Test fun stack() {
        val s = Stack<String>()
        assertTrue(s.isEmpty())
        assertNull(s.pop())
        s.push("a"); s.push("b")
        assertEquals(2, s.size)
        assertEquals("b", s.peek())
        assertEquals("b", s.pop())
        assertEquals("a", s.pop())
        assertTrue(s.isEmpty())
    }

    @Test fun invert() {
        assertEquals(mapOf(1 to listOf("a", "c"), 2 to listOf("b")), mapOf("a" to 1, "b" to 2, "c" to 1).invert())
    }

    @Test fun isSorted() {
        assertTrue(listOf(1, 2, 2, 5).isSorted())
        assertFalse(listOf("b", "a").isSorted())
        assertTrue(emptyList<Int>().isSorted())
    }

    @Test fun cache() {
        val cache = Cache<Int, String> { "value-$it" }
        assertEquals("value-1", cache.get(1))
        assertEquals("value-1", cache.get(1))
        assertEquals("value-2", cache.get(2))
        assertEquals(2, cache.loadCount)
    }

    @Test fun email() {
        assertEquals("example.com", Email("oscar@example.com").domain)
        assertFailsWith<IllegalArgumentException> { Email("not-an-email") }
    }

    @Test fun countingList() {
        val list = CountingList<String>()
        list.add("a"); list.add("b")
        assertEquals(2, list.size)
        assertEquals("b", list[1])
        assertEquals(2, list.addCount)
    }

    @Test fun lazySettings() {
        val s = Settings()
        assertEquals(0, s.loads)
        assertEquals("jdbc:postgresql://db:5432/jobs", s.connectionString)
        s.connectionString
        assertEquals(1, s.loads)
    }

    @Test fun countOf() {
        val mixed = listOf(1, "a", 2.0, "b", null, 3)
        assertEquals(2, mixed.countOf<Int>())
        assertEquals(2, mixed.countOf<String>())
        assertEquals(1, mixed.countOf<Double>())
    }
}
