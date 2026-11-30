package exercises

import exercises.e02.*
import kotlin.test.*

class E02NullSafetyTest {
    private val full = User("oscar", "oscar@example.com", Address("1 Main St", "Seattle"))
    private val noCity = User("bob", null, Address("2 Pine St", null))
    private val noAddress = User("carol", null, null)

    @Test fun lengthOrZero() {
        assertEquals(5, lengthOrZero("hello"))
        assertEquals(0, lengthOrZero(null))
    }

    @Test fun cityOf() {
        assertEquals("Seattle", cityOf(full))
        assertEquals("Unknown", cityOf(noCity))
        assertEquals("Unknown", cityOf(noAddress))
        assertEquals("Unknown", cityOf(null))
    }

    @Test fun parseTimeoutMs() {
        assertEquals(300, parseTimeoutMs(" 300 "))
        assertEquals(5000, parseTimeoutMs(null))
        assertEquals(5000, parseTimeoutMs(""))
        assertEquals(5000, parseTimeoutMs("abc"))
        assertEquals(5000, parseTimeoutMs("-10"))
        assertEquals(5000, parseTimeoutMs("0"))
    }

    @Test fun firstValidEmail() {
        assertEquals("a@b.com", firstValidEmail(listOf(null, "nope", "a@b.com", "c@d.com")))
        assertNull(firstValidEmail(listOf(null, "nope")))
        assertNull(firstValidEmail(emptyList()))
    }

    @Test fun requireRegion() {
        assertEquals("us-west-2", requireRegion(mapOf("region" to "us-west-2")))
        val e = assertFailsWith<IllegalArgumentException> { requireRegion(emptyMap()) }
        assertEquals("region is required", e.message)
    }

    @Test fun shout() {
        assertEquals("OSCAR@EXAMPLE.COM", shout(full))
        assertNull(shout(noCity))
        assertNull(shout(null))
    }
}
