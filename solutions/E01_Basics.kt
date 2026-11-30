package exercises.e01

// SOLUTIONS — only peek after you tried!

fun fizzBuzz(n: Int): String = when {
    n % 15 == 0 -> "FizzBuzz"
    n % 3 == 0 -> "Fizz"
    n % 5 == 0 -> "Buzz"
    else -> n.toString()
}

fun sumOfEvens(upTo: Int): Int {
    var sum = 0
    for (i in 0..upTo step 2) sum += i
    return sum
}

fun formatDuration(totalSeconds: Int): String {
    val h = totalSeconds / 3600
    val m = (totalSeconds % 3600) / 60
    val s = totalSeconds % 60
    return "${pad(h)}:${pad(m)}:${pad(s)}"
}

private fun pad(n: Int) = n.toString().padStart(2, '0')

fun grade(score: Int): Char = when (score) {
    in 90..100 -> 'A'
    in 80..<90 -> 'B'
    in 70..<80 -> 'C'
    in 0..<70 -> 'F'
    else -> throw IllegalArgumentException("invalid score $score")
}

fun greeting(name: String, timeOfDay: String = "morning"): String = "Good $timeOfDay, $name!"

fun maxOfThree(a: Int, b: Int, c: Int): Int = if (a >= b && a >= c) a else if (b >= c) b else c
