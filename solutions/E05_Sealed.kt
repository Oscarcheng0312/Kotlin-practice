package exercises.e05

import kotlin.math.PI

sealed interface Shape {
    data class Circle(val radius: Double) : Shape
    data class Rectangle(val width: Double, val height: Double) : Shape
    data class Triangle(val base: Double, val height: Double) : Shape
}

fun area(shape: Shape): Double = when (shape) {
    is Shape.Circle -> PI * shape.radius * shape.radius
    is Shape.Rectangle -> shape.width * shape.height
    is Shape.Triangle -> 0.5 * shape.base * shape.height
}

sealed interface ParseResult {
    data class Success(val value: Int) : ParseResult
    data class Failure(val reason: String) : ParseResult
}

fun parseAge(input: String): ParseResult {
    val n = input.trim().toIntOrNull() ?: return ParseResult.Failure("not a number")
    return if (n in 0..150) ParseResult.Success(n) else ParseResult.Failure("out of range")
}

fun describe(result: ParseResult): String = when (result) {
    is ParseResult.Success -> "age=${result.value}"
    is ParseResult.Failure -> "error: ${result.reason}"
}

fun safeDivide(a: Int, b: Int): Result<Int> = runCatching { a / b }

sealed interface Light {
    data object Red : Light
    data object Green : Light
    data object Yellow : Light
    data class Flashing(val reason: String) : Light
}

fun next(light: Light): Light = when (light) {
    Light.Red -> Light.Green
    Light.Green -> Light.Yellow
    Light.Yellow -> Light.Red
    is Light.Flashing -> Light.Red
}

fun sumOfAges(inputs: List<String>): Int =
    inputs.map(::parseAge).filterIsInstance<ParseResult.Success>().sumOf { it.value }
