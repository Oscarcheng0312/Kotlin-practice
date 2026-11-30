// =====================================================================
// LESSON 06 — Extension functions & Scope functions
// These are what make Kotlin code look "Kotlin-y". You'll see them everywhere
// in your team's codebase, so learn to READ them fluently.
// =====================================================================
package lessons.l06

// ---------------------------------------------------------------------
// 1. Extension functions: add methods to existing types (even String!)
// ---------------------------------------------------------------------
// Java: StringUtils.isEmail(s)     Kotlin: s.isEmail()
// Under the hood it's just a static method; `this` is the receiver.
fun String.isEmail(): Boolean = contains("@") && substringAfter("@").contains(".")

fun Int.toPercent(): String = "$this%"

// Extension on a nullable type
fun String?.orDash(): String = if (this.isNullOrBlank()) "-" else this

// Extension properties
val String.lastChar: Char get() = this[length - 1]

// Extensions on your own / generic types
fun <T> List<T>.secondOrNull(): T? = if (size >= 2) this[1] else null

// ---------------------------------------------------------------------
// 2. infix functions & operator overloading
// ---------------------------------------------------------------------
data class Money(val cents: Long) {
    operator fun plus(other: Money) = Money(cents + other.cents)     // a + b
    operator fun times(n: Int) = Money(cents * n)                     // a * 3
    override fun toString() = "$${cents / 100}.${(cents % 100).toString().padStart(2, '0')}"
}
infix fun Int.dollars(c: Int) = Money(this * 100L + c)                // 5 dollars 50

// ---------------------------------------------------------------------
// 3. Scope functions: let, run, with, apply, also
// ---------------------------------------------------------------------
// They all run a block on an object. Differences:
//
//   function | object referred as | returns
//   ---------|--------------------|-------------------
//   let      | it                 | lambda result
//   run      | this               | lambda result
//   with(x)  | this               | lambda result
//   apply    | this               | the object itself
//   also     | it                 | the object itself
//
// Typical uses:
//   let   → null checks & transforming:      x?.let { use(it) }
//   apply → configuring an object (builder): Foo().apply { a = 1; b = 2 }
//   also  → side effects (logging) in a chain
//   run   → compute something using an object's members
//   with  → grouping calls on one object

class HttpRequest {
    var url: String = ""
    var method: String = "GET"
    val headers = mutableMapOf<String, String>()
    override fun toString() = "$method $url $headers"
}

fun scopeFunctions() {
    // apply — configure & return the object
    val req = HttpRequest().apply {
        url = "https://api.example.com/jobs"
        method = "POST"
        headers["Content-Type"] = "application/json"
    }
    println(req)

    // also — side effect, returns same object
    val numbers = mutableListOf(1, 2, 3)
        .also { println("before adding: $it") }
        .apply { add(4) }
    println(numbers)

    // let — transform / null-safe
    val length = "hello".let { it.length * 2 }
    val maybe: String? = null
    maybe?.let { println("never runs") }
    println(length)

    // run — compute a result using `this`
    val summary = req.run { "$method to $url with ${headers.size} header(s)" }
    println(summary)

    // with — call many things on one object
    val text = with(StringBuilder()) {
        append("a")
        append("b")
        toString()
    }
    println(text)

    // takeIf / takeUnless — return the object or null
    val port = "8080".toIntOrNull()?.takeIf { it in 1..65535 } ?: 80
    println(port)
}

// ---------------------------------------------------------------------
// 4. Lambdas with receiver → mini DSLs (how Gradle .kts & Ktor work!)
// ---------------------------------------------------------------------
// `HtmlBuilder.() -> Unit` means: a lambda where `this` is an HtmlBuilder.
class HtmlBuilder {
    private val sb = StringBuilder()
    fun h1(text: String) { sb.append("<h1>$text</h1>") }
    fun p(text: String) { sb.append("<p>$text</p>") }
    fun build() = sb.toString()
}

fun html(block: HtmlBuilder.() -> Unit): String = HtmlBuilder().apply(block).build()

fun main() {
    println("oscar@example.com".isEmail())
    println(42.toPercent())
    val missing: String? = null
    println(missing.orDash())
    println("kotlin".lastChar)
    println(listOf("a", "b", "c").secondOrNull())

    val price = 5 dollars 50
    println(price + (2 dollars 0) * 3)

    scopeFunctions()

    val page = html {
        h1("Hello")
        p("Built with a Kotlin DSL")
    }
    println(page)
}

// NEXT: exercises/E06_Extensions.kt
