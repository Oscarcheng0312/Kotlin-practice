package exercises

import exercises.e06.*
import kotlin.test.*

class E06ExtensionsTest {
    @Test fun isPalindrome() {
        assertTrue("A man, a plan, a canal: Panama".isPalindrome())
        assertTrue("".isPalindrome())
        assertFalse("kotlin".isPalindrome())
    }

    @Test fun toSlug() {
        assertEquals("hello-world-2026", "  Hello, World! 2026 ".toSlug())
        assertEquals("kotlin-for-java-devs", "Kotlin for Java devs".toSlug())
    }

    @Test fun median() {
        assertEquals(2.0, listOf(3, 1, 2).median())
        assertEquals(2.5, listOf(4, 1, 3, 2).median())
        assertNull(emptyList<Int>().median())
    }

    @Test fun isPrime() {
        assertEquals(listOf(2, 3, 5, 7, 11, 13, 17, 19), (0..20).filter { it.isPrime })
    }

    @Test fun percentOf() {
        assertEquals(12.5, 25 percentOf 200)
        assertEquals(0.0, 5 percentOf 0)
    }

    @Test fun productionConfigUsesApply() {
        val c = productionConfig()
        assertEquals("0.0.0.0", c.host)
        assertEquals(8443, c.port)
        assertEquals(500, c.maxConnections)
        assertEquals(listOf("prod", "us-west-2"), c.tags)
    }

    @Test fun portOrDefault() {
        assertEquals(9000, portOrDefault("9000"))
        assertEquals(8080, portOrDefault("70000"))
        assertEquals(8080, portOrDefault("http"))
        assertEquals(8080, portOrDefault(null))
    }

    @Test fun queryDsl() {
        val sql = query {
            table = "jobs"
            where("status = 'FAILED'")
            where("region = 'us-west-2'")
        }
        assertEquals("SELECT * FROM jobs WHERE status = 'FAILED' AND region = 'us-west-2'", sql)
        assertEquals("SELECT * FROM users", query { table = "users" })
    }
}
