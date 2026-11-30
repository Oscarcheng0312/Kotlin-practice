package exercises.e06

// =====================================================================
// EXERCISES 06 — Extensions & scope functions
// (after lessons/L06_ExtensionsAndScopeFunctions.kt)
// Check: ./gradlew test --tests "exercises.E06*"
// =====================================================================

// 1. Extension: true if the string reads the same backwards, ignoring case
//    and anything that's not a letter/digit. "A man, a plan, a canal: Panama" -> true
fun String.isPalindrome(): Boolean = TODO()

// 2. Extension: URL slug. "  Hello, World! 2026 " -> "hello-world-2026"
fun String.toSlug(): String = TODO()

// 3. Extension: median of the list, or null if empty.
//    [3,1,2] -> 2.0   [4,1,3,2] -> 2.5
fun List<Int>.median(): Double? = TODO()

// 4. Extension PROPERTY: is this Int a prime number?
val Int.isPrime: Boolean
    get() = TODO()

// 5. infix function: `25 percentOf 200` -> 12.5   (0 when total is 0)
infix fun Int.percentOf(total: Int): Double = TODO()

class ServerConfig {
    var host: String = "localhost"
    var port: Int = 80
    var maxConnections: Int = 10
    val tags: MutableList<String> = mutableListOf()
}

// 6. Using `apply`, return a ServerConfig with host "0.0.0.0", port 8443,
//    maxConnections 500, and tags ["prod", "us-west-2"].
fun productionConfig(): ServerConfig = TODO()

// 7. Parse a port. Return it only if it's a number in 1..65535, else 8080.
//    Try a one-liner with ?.  takeIf  and  ?:
fun portOrDefault(raw: String?): Int = TODO()

// 8. Mini-DSL (lambda with receiver). Make this work:
//      query {
//          table = "jobs"
//          where("status = 'FAILED'")
//          where("region = 'us-west-2'")
//      }
//    -> "SELECT * FROM jobs WHERE status = 'FAILED' AND region = 'us-west-2'"
//    With no where() calls -> "SELECT * FROM jobs"
class QueryBuilder {
    var table: String = ""
    fun where(condition: String) { TODO() }
    fun build(): String = TODO()
}

fun query(block: QueryBuilder.() -> Unit): String = TODO()
