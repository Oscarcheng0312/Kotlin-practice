package exercises.e01

// =====================================================================
// EXERCISES 01 — Basics  (after lessons/L01_Basics.kt)
// Replace each TODO() with your implementation.
// Check:  ./gradlew test --tests "exercises.E01*"
//    or:  click ▶ next to the test class in src/test/kotlin/exercises/E01BasicsTest.kt
// =====================================================================

// 1. Return "Fizz" if n divisible by 3, "Buzz" if by 5, "FizzBuzz" if both,
//    otherwise the number as a string. Use `when`.
fun fizzBuzz(n: Int): String = when {
    n % 15 == 0 -> "FizzBuzz"
    n % 5 == 0 -> "Buzz"
    n % 3 == 0 -> "Fizz"
    else -> n.toString()
}

// 2. Sum of all even numbers from 0 to upTo (inclusive). Use a for loop with a range + step.
fun sumOfEvens(upTo: Int): Int {
    var sum = 0
    for (i in 0 .. upTo step 2) {
        sum += i
    }
    return sum
}

// 3. Format seconds as "HH:MM:SS". e.g. 3725 -> "01:02:05"
//    Hint: String.padStart(2, '0') and string templates.
fun formatDuration(totalSeconds: Int): String = TODO()

// 4. 90..100 -> 'A', 80..89 -> 'B', 70..79 -> 'C', 0..69 -> 'F'.
//    Anything else: throw IllegalArgumentException. Use `when` with ranges (`in`).
fun grade(score: Int): Char = when (score) {
    in 90..100 -> 'A'
    in 80 .. 89 -> 'B'
    in 70 .. 79 -> 'C'
    in 0 .. 69 -> 'F'
    else -> throw IllegalArgumentException("invalid score $score")
}

// 5. Return "Good <timeOfDay>, <name>!". timeOfDay should default to "morning".
//    (Replace the TODO default value in the signature, too!)
fun greeting(name: String, timeOfDay: String = TODO("default value")): String = TODO()

// 6. Return the largest of three numbers using `if` AS AN EXPRESSION
//    (don't use maxOf or Math.max).
fun maxOfThree(a: Int, b: Int, c: Int): Int = TODO()
