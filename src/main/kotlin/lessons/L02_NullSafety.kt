// =====================================================================
// LESSON 02 — Null Safety  (the #1 difference from Java)
// =====================================================================
package lessons.l02

// In Kotlin, nullability is part of the TYPE.
//   String   -> can NEVER be null (compiler-enforced)
//   String?  -> may be null
// The goal: NullPointerException becomes a compile error, not a 3am page.

data class Address(val city: String?)
data class User(val name: String, val email: String?, val address: Address?)

fun main() {
    basics()
    safeCalls()
    elvis()
    smartCasts()
    letForNullables()
    println(findUser(1))
    println(findUser(99))
    collectionsAndNull()
}

fun basics() {
    val a: String = "abc"
    // a = null                 // ❌ compile error
    var b: String? = "abc"
    b = null                    // ✅ fine

    println(a.length)
    // println(b.length)        // ❌ compile error: b might be null
    println(b?.length)          // ✅ safe call → prints "null"
}

// ---------------------------------------------------------------------
// Safe call ?.   — "if not null, call it, otherwise the result is null"
// ---------------------------------------------------------------------
fun safeCalls() {
    val user = User("oscar", null, Address("Seattle"))
    // Java: user != null && user.getAddress() != null ? user.getAddress().getCity() : null
    val city: String? = user.address?.city
    println(city?.uppercase())
}

// ---------------------------------------------------------------------
// Elvis ?:   — "if left side is null, use the right side"
// ---------------------------------------------------------------------
fun elvis() {
    val email: String? = null
    val display = email ?: "no-email@example.com"
    println(display)

    // The right side can also be `return` or `throw` — very common idiom:
    fun requireEmail(u: User): String =
        u.email ?: throw IllegalArgumentException("user ${u.name} has no email")

    try {
        requireEmail(User("x", null, null))
    } catch (e: IllegalArgumentException) {
        println("caught: ${e.message}")
    }
}

// ---------------------------------------------------------------------
// Smart casts — after a null check, the compiler knows it's non-null
// ---------------------------------------------------------------------
fun smartCasts() {
    val s: String? = listOf("hello", null).random()
    if (s != null) {
        println(s.length)       // s is String here, no ?. needed
    }
    // Early return pattern
    if (s == null) return
    println(s.uppercase())      // still smart cast
}

// ---------------------------------------------------------------------
// ?.let { } — run a block only when value is non-null
// ---------------------------------------------------------------------
fun letForNullables() {
    val email: String? = "oscar@example.com"
    email?.let { println("Sending mail to $it") }   // `it` is the non-null value
}

// ---------------------------------------------------------------------
// !! — "I promise this isn't null" (throws NPE if wrong). AVOID in prod code.
// ---------------------------------------------------------------------
fun findUser(id: Int): String {
    val users = mapOf(1 to "oscar")
    // map[key] returns String? because the key might be missing.
    val name = users[id] ?: return "not found"
    return "found $name"
    // users[id]!!   ← works, but crashes on missing key. Prefer ?: / requireNotNull
}

fun collectionsAndNull() {
    val raw: List<String?> = listOf("1", null, "x", "3")
    val nums: List<Int> = raw
        .filterNotNull()            // List<String>
        .mapNotNull { it.toIntOrNull() } // drops "x"
    println(nums)                   // [1, 3]

    // Precondition helpers (throw nicer exceptions than !!)
    val config: String? = "prod"
    val env = requireNotNull(config) { "config must be set" }
    check(env.isNotBlank()) { "env must not be blank" }
    println(env)
}

// ---------------------------------------------------------------------
// JAVA INTEROP NOTE: "platform types"
// Values coming from Java code (e.g. AWS SDK getters) show as `String!`
// in IntelliJ: Kotlin doesn't know if they can be null. Treat them as
// nullable unless the Java side is annotated @NonNull.
//   val bucket: String? = javaObject.getBucket()   // be explicit & safe
//
// NEXT: exercises/E02_NullSafety.kt
// =====================================================================
