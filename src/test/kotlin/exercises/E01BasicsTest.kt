package exercises

import exercises.e01.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class E01BasicsTest {
    @Test fun fizzBuzz() {
        assertEquals("1", fizzBuzz(1))
        assertEquals("Fizz", fizzBuzz(9))
        assertEquals("Buzz", fizzBuzz(10))
        assertEquals("FizzBuzz", fizzBuzz(30))
    }

    @Test fun sumOfEvens() {
        assertEquals(0, sumOfEvens(0))
        assertEquals(6, sumOfEvens(5))     // 0+2+4
        assertEquals(30, sumOfEvens(10))   // 0+2+4+6+8+10
    }

    @Test fun formatDuration() {
        assertEquals("00:00:00", formatDuration(0))
        assertEquals("01:02:05", formatDuration(3725))
        assertEquals("10:00:59", formatDuration(36059))
    }

    @Test fun grade() {
        assertEquals('A', grade(95))
        assertEquals('B', grade(80))
        assertEquals('C', grade(79))
        assertEquals('F', grade(0))
        assertFailsWith<IllegalArgumentException> { grade(101) }
        assertFailsWith<IllegalArgumentException> { grade(-1) }
    }

    @Test fun greeting() {
        assertEquals("Good evening, Oscar!", greeting("Oscar", "evening"))
        assertEquals("Good morning, Oscar!", greeting("Oscar"))   // uses the default
    }

    @Test fun maxOfThree() {
        assertEquals(3, maxOfThree(1, 2, 3))
        assertEquals(3, maxOfThree(3, 2, 1))
        assertEquals(3, maxOfThree(1, 3, 2))
        assertEquals(5, maxOfThree(5, 5, 5))
    }
}
