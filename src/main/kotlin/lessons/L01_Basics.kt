// =====================================================================
// LESSON 01 — Basic Syntax
// Run: click the green ▶ next to `fun main()` in IntelliJ.
// =====================================================================
package lessons.l01

// ---------------------------------------------------------------------
// 1. Entry point
// ---------------------------------------------------------------------
// Java:   public class Main { public static void main(String[] args) { ... } }
// Kotlin: a top-level function. No class needed, no `static`, no `;`.
fun main() {
    variables()
    stringTemplates()
    println(add(2, 3))
    println(multiply(4, 5))
    greet("Oscar")
    greet("Oscar", greeting = "Welcome back")      // named argument
    println(classify(7))
    println(describe(42))
    println(describe("hello"))
    loops()
    println(max(3, 9))
}

// ---------------------------------------------------------------------
// 2. Variables: val vs var
// ---------------------------------------------------------------------
fun variables() {
    // val = read-only (like Java `final`). Prefer val by default.
    val name: String = "Kotlin"
    // var = mutable.
    var count: Int = 0
    count += 1

    // Type inference: you usually omit the type.
    val year = 2026          // Int
    val pi = 3.14            // Double
    val ok = true            // Boolean
    val big = 10_000_000_000L // Long (underscores allowed for readability)

    // Types are always objects in source code (no int vs Integer split).
    // The compiler still uses primitives under the hood when it can.
    val n: Int = 5
    println(n.toString() + " " + n.coerceAtLeast(10))

    // No implicit widening! In Java `long x = someInt;` works.
    // In Kotlin you must convert explicitly:
    val asLong: Long = n.toLong()

    // Compile-time constant (top-level or in object): `const val` (see below)
    println("$name $count $year $pi $ok $big $asLong $MAX_RETRIES")
}

const val MAX_RETRIES = 3   // like `public static final int MAX_RETRIES = 3;`

// ---------------------------------------------------------------------
// 3. String templates & raw strings
// ---------------------------------------------------------------------
fun stringTemplates() {
    val user: String = "oscar"
    val items = listOf("a", "b", "c")
    // Java: "Hello " + user + ", you have " + items.size() + " items"
    println("Hello $user, you have ${items.size} items")   // ${expr} for expressions

    // Raw (multi-line) string, like Java text blocks
    val json = """
        {
          "user": "$user",
          "count": ${items.size}
        }
    """.trimIndent()
    println(json)

    // Equality: == calls .equals() (structural). === is reference equality.
    val a = "hi"
    val b = String(charArrayOf('h', 'i'))
    println(a == b)   // true   (Java: a.equals(b))
    println(a === b)  // false  (Java: a == b)
}

// ---------------------------------------------------------------------
// 4. Functions
// ---------------------------------------------------------------------
// Syntax: fun name(param: Type): ReturnType { ... }   (type AFTER the name)

fun add(a: Int, b: Int): Int {
    return a + b
}

// Expression body: when the function is a single expression.
// Return type inferred.
fun multiply(a: Int, b: Int) = a * b

// Default arguments replace most Java overloads.
// `Unit` is Kotlin's `void` — and you can omit it.
fun greet(name: String, greeting: String = "Hello"): Unit {
    println("$greeting, $name!")
}

// ---------------------------------------------------------------------
// 5. if and when are EXPRESSIONS (they return values)
// ---------------------------------------------------------------------
// There is no ternary operator `a ? b : c`. Use `if` as an expression.
fun max(a: Int, b: Int) = if (a > b) a else b

// `when` = a much more powerful `switch`. No fall-through, no `break`.
fun classify(n: Int): String = when {
    n < 0 -> "negative"
    n == 0 -> "zero"
    n % 2 == 0 -> "even"
    else -> "odd"
}

// `when` with a subject; `Any` is Kotlin's `Object`.
// `is` = `instanceof`, and it SMART CASTS: after the check, `x` is that type.
fun describe(x: Any): String = when (x) {
    1, 2, 3 -> "small number"
    in 4..100 -> "medium number"
    is String -> "a string of length ${x.length}"  // no cast needed!
    is Int -> "some other Int"
    else -> "unknown"
}

// ---------------------------------------------------------------------
// 6. Loops and ranges
// ---------------------------------------------------------------------
fun loops() {
    // Java: for (int i = 0; i <= 4; i++)
    for (i in 0..4) print("$i ")          // 0..4 inclusive
    println()
    for (i in 0 until 4) print("$i ")     // 0,1,2,3 (exclusive end). Also: 0..<4
    println()
    for (i in 10 downTo 0 step 3) print("$i ")
    println()

    val fruits = listOf("apple", "banana", "cherry")
    for (fruit in fruits) print("$fruit ")
    println()
    for ((index, fruit) in fruits.withIndex()) print("$index=$fruit ")
    println()

    var x = 3
    while (x > 0) { x-- }

    // `in` also checks membership
    if ("apple" in fruits) println("found apple")
    if (5 !in 1..3) println("5 is not in 1..3")
}

// ---------------------------------------------------------------------
// KEY TAKEAWAYS (Java → Kotlin)
//   final int x = 1;        →  val x = 1
//   int x = 1;              →  var x = 1
//   String f(int a)         →  fun f(a: Int): String
//   void                    →  Unit (omit it)
//   Object                  →  Any
//   instanceof + cast       →  is (smart cast)
//   switch                  →  when (expression)
//   a ? b : c               →  if (a) b else c
//   a.equals(b)             →  a == b
//   a == b (reference)      →  a === b
//
// NEXT: do src/main/kotlin/exercises/E01_Basics.kt
// =====================================================================
