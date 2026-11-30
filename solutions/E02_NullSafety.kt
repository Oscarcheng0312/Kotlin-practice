package exercises.e02

data class Address(val street: String?, val city: String?)
data class User(val name: String, val email: String?, val address: Address?)

fun lengthOrZero(s: String?): Int = s?.length ?: 0

fun cityOf(user: User?): String = user?.address?.city ?: "Unknown"

fun parseTimeoutMs(raw: String?): Long {
    val parsed = raw?.trim()?.toLongOrNull() ?: return 5000
    return if (parsed > 0) parsed else 5000
}

fun firstValidEmail(candidates: List<String?>): String? =
    candidates.filterNotNull().firstOrNull { "@" in it }

fun requireRegion(config: Map<String, String>): String =
    config["region"] ?: throw IllegalArgumentException("region is required")

fun shout(user: User?): String? = user?.email?.uppercase()
