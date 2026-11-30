package exercises

import exercises.e05.*
import kotlin.math.PI
import kotlin.test.*

class E05SealedTest {
    @Test fun area() {
        assertEquals(PI * 4, area(Shape.Circle(2.0)), 1e-9)
        assertEquals(6.0, area(Shape.Rectangle(2.0, 3.0)), 1e-9)
        assertEquals(5.0, area(Shape.Triangle(2.0, 5.0)), 1e-9)
    }

    @Test fun parseAge() {
        assertEquals(ParseResult.Success(30), parseAge(" 30 "))
        assertEquals(ParseResult.Success(0), parseAge("0"))
        assertEquals(ParseResult.Failure("not a number"), parseAge("thirty"))
        assertEquals(ParseResult.Failure("out of range"), parseAge("200"))
        assertEquals(ParseResult.Failure("out of range"), parseAge("-1"))
    }

    @Test fun describe() {
        assertEquals("age=42", describe(ParseResult.Success(42)))
        assertEquals("error: oops", describe(ParseResult.Failure("oops")))
    }

    @Test fun safeDivide() {
        assertEquals(5, safeDivide(10, 2).getOrNull())
        val failed = safeDivide(1, 0)
        assertTrue(failed.isFailure)
        assertIs<ArithmeticException>(failed.exceptionOrNull())
    }

    @Test fun trafficLight() {
        assertEquals(Light.Green, next(Light.Red))
        assertEquals(Light.Yellow, next(Light.Green))
        assertEquals(Light.Red, next(Light.Yellow))
        assertEquals(Light.Red, next(Light.Flashing("power outage")))
    }

    @Test fun sumOfAges() {
        assertEquals(60, sumOfAges(listOf("10", "abc", "50", "999")))
        assertEquals(0, sumOfAges(emptyList()))
    }
}
