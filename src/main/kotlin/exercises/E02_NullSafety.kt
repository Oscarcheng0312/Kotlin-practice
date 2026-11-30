package exercises.e02

// =====================================================================
// EXERCISES 02 — Null Safety  (after lessons/L02_NullSafety.kt)
// Rule: do NOT use `!!` anywhere in this file.
// Check: ./gradlew test --tests "exercises.E02*"
// =====================================================================

data class Address(val street: String?, val city: String?)
data class User(val name: String, val email: String?, val address: Address?)

// 1. Length of s, or 0 when s is null. One line with ?. and ?:
fun lengthOrZero(s: String?): Int = TODO()

// 2. The user's city, or "Unknown" if the user, address or city is null.
fun cityOf(user: User?): String = TODO()

// 3. Parse a timeout from config. Return 5000 when raw is null, blank,
//    not a number, or not positive. Leading/trailing spaces are allowed: " 300 " -> 300
//    Hint: toLongOrNull(), and `?: return 5000` is a neat trick.
fun parseTimeoutMs(raw: String?): Long = TODO()

// 4. First candidate that is non-null and contains "@", or null.
fun firstValidEmail(candidates: List<String?>): String? = TODO()

// 5. Return config["region"]; if missing, throw IllegalArgumentException("region is required").
fun requireRegion(config: Map<String, String>): String = TODO()

// 6. The user's email in UPPERCASE, or null if user/email is null.
fun shout(user: User?): String? = TODO()
