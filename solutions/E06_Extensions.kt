package exercises.e06

fun String.isPalindrome(): Boolean {
    val cleaned = lowercase().filter { it.isLetterOrDigit() }
    return cleaned == cleaned.reversed()
}

fun String.toSlug(): String =
    lowercase()
        .split(Regex("[^a-z0-9]+"))
        .filter { it.isNotEmpty() }
        .joinToString("-")

fun List<Int>.median(): Double? {
    if (isEmpty()) return null
    val s = sorted()
    val mid = size / 2
    return if (size % 2 == 1) s[mid].toDouble() else (s[mid - 1] + s[mid]) / 2.0
}

val Int.isPrime: Boolean
    get() = this > 1 && (2..Math.sqrt(this.toDouble()).toInt()).none { this % it == 0 }

infix fun Int.percentOf(total: Int): Double = if (total == 0) 0.0 else this * 100.0 / total

class ServerConfig {
    var host: String = "localhost"
    var port: Int = 80
    var maxConnections: Int = 10
    val tags: MutableList<String> = mutableListOf()
}

fun productionConfig(): ServerConfig = ServerConfig().apply {
    host = "0.0.0.0"
    port = 8443
    maxConnections = 500
    tags += "prod"
    tags += "us-west-2"
}

fun portOrDefault(raw: String?): Int = raw?.toIntOrNull()?.takeIf { it in 1..65535 } ?: 8080

class QueryBuilder {
    private val conditions = mutableListOf<String>()
    var table: String = ""
    fun where(condition: String) { conditions += condition }
    fun build(): String =
        "SELECT * FROM $table" + if (conditions.isEmpty()) "" else " WHERE " + conditions.joinToString(" AND ")
}

fun query(block: QueryBuilder.() -> Unit): String = QueryBuilder().apply(block).build()
