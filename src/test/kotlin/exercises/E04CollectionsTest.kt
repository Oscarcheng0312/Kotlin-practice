package exercises

import exercises.e04.*
import kotlin.test.*

class E04CollectionsTest {
    private val staff = listOf(
        Employee("alice", "video", 150, 34),
        Employee("bob", "video", 120, 45),
        Employee("carol", "audio", 130, 29),
        Employee("dave", "infra", 110, 51),
        Employee("erin", "video", 90, 23),
        Employee("frank", "audio", 100, 38),
    )

    @Test fun namesSortedBySalaryDesc() {
        assertEquals(listOf("alice", "carol", "bob", "dave", "frank", "erin"), namesSortedBySalaryDesc(staff))
    }

    @Test fun averageSalaryByDepartment() {
        assertEquals(mapOf("video" to 120.0, "audio" to 115.0, "infra" to 110.0), averageSalaryByDepartment(staff))
    }

    @Test fun oldestPerDepartment() {
        assertEquals(mapOf("video" to "bob", "audio" to "frank", "infra" to "dave"), oldestPerDepartment(staff))
    }

    @Test fun departmentsWithMoreThan() {
        assertEquals(setOf("video", "audio"), departmentsWithMoreThan(staff, 1))
        assertEquals(setOf("video"), departmentsWithMoreThan(staff, 2))
        assertEquals(emptySet(), departmentsWithMoreThan(staff, 3))
    }

    @Test fun wordFrequency() {
        assertEquals(mapOf("hi" to 2, "bye" to 1), wordFrequency("Hi, hi! Bye."))
        assertEquals(emptyMap(), wordFrequency("  ...  "))
    }

    @Test fun topWords() {
        val text = "the cat and the dog and the bird. A cat!"
        assertEquals(listOf("the", "and", "cat"), topWords(text, 3))
        assertEquals(listOf("the"), topWords(text, 1))
    }

    @Test fun payrollReport() {
        val report = payrollReport(staff.take(3))
        assertEquals("alice: 150\nbob: 120\ncarol: 130", report)
    }
}
