package exercises.e05

// =====================================================================
// EXERCISES 05 — Sealed types & errors  (after lessons/L05_SealedAndErrors.kt)
// Rule: no `else` branches in your `when`s. Let the compiler check exhaustiveness.
// Check: ./gradlew test --tests "exercises.E05*"
// =====================================================================

sealed interface Shape {
    data class Circle(val radius: Double) : Shape
    data class Rectangle(val width: Double, val height: Double) : Shape
    data class Triangle(val base: Double, val height: Double) : Shape
}

// 1. Area of any shape. (circle: PI*r*r, triangle: 0.5*base*height)
fun area(shape: Shape): Double = TODO()

sealed interface ParseResult {
    data class Success(val value: Int) : ParseResult
    data class Failure(val reason: String) : ParseResult
}

// 2. Parse an age (spaces allowed around it).
//    - not an integer       -> Failure("not a number")
//    - outside 0..150       -> Failure("out of range")
//    - otherwise            -> Success(value)
fun parseAge(input: String): ParseResult = TODO()

// 3. Success -> "age=<value>",  Failure -> "error: <reason>"
fun describe(result: ParseResult): String = TODO()

// 4. Divide a by b, returning a Result. Division by zero → a failed Result
//    (holding the ArithmeticException). Hint: runCatching
fun safeDivide(a: Int, b: Int): Result<Int> = TODO()

// 5. Traffic-light state machine:
//    Red -> Green -> Yellow -> Red. Flashing (any reason) -> Red.
sealed interface Light {
    data object Red : Light
    data object Green : Light
    data object Yellow : Light
    data class Flashing(val reason: String) : Light
}

fun next(light: Light): Light = TODO()

// 6. Parse every input with parseAge and sum the successful ones, ignoring failures.
//    Hint: filterIsInstance<ParseResult.Success>()
fun sumOfAges(inputs: List<String>): Int = TODO()

// 7. BONUS (no test): add `data class Square(val side: Double) : Shape` above.
//    Watch the compiler flag `area()` as non-exhaustive. Then fix it.
