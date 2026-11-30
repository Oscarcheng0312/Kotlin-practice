// =====================================================================
// LESSON 07 — Generics, Delegation, Inline/Reified, Java Interop
// (Intermediate level)
// =====================================================================
package lessons.l07

import kotlin.properties.Delegates

// ---------------------------------------------------------------------
// 1. Generics
// ---------------------------------------------------------------------
class Box<T>(val value: T) {
    fun <R> map(transform: (T) -> R): Box<R> = Box(transform(value))
}

// Upper bound — Java: <T extends Comparable<T>>
fun <T : Comparable<T>> maxOf3(a: T, b: T, c: T): T = maxOf(a, maxOf(b, c))

// Variance:  out = producer (Java ? extends), in = consumer (Java ? super)
interface Source<out T> { fun next(): T }          // only RETURNS T
interface Sink<in T> { fun put(item: T) }          // only ACCEPTS T
// Because List<out E> is covariant, List<String> IS a List<Any>:
val anyList: List<Any> = listOf("a", "b")

// A typical backend type: a generic API response
sealed interface ApiResponse<out T> {
    data class Ok<T>(val data: T) : ApiResponse<T>
    data class Err(val code: Int, val message: String) : ApiResponse<Nothing>
}

// ---------------------------------------------------------------------
// 2. inline + reified: access the generic type at runtime
// ---------------------------------------------------------------------
// In Java, generics are erased: you'd pass `Class<T> clazz`.
// With `inline` + `reified`, Kotlin substitutes the real type at the call site.
inline fun <reified T> List<Any>.filterType(): List<T> = filter { it is T }.map { it as T }
// (stdlib already has this as filterIsInstance<T>())

// ---------------------------------------------------------------------
// 3. Property delegation: `by`
// ---------------------------------------------------------------------
class Service {
    // lazy: computed on first access, thread-safe by default
    val expensiveClient: String by lazy {
        println("  (initializing client...)")
        "S3Client(region=us-west-2)"
    }

    // observable: run code on every change
    var status: String by Delegates.observable("idle") { _, old, new ->
        println("  status: $old -> $new")
    }

    // lateinit: non-null var that is set later (e.g. by DI frameworks / test setup)
    lateinit var config: String
    fun isConfigured() = this::config.isInitialized
}

// ---------------------------------------------------------------------
// 4. Class delegation: implement an interface by forwarding to another object
// ---------------------------------------------------------------------
// Java needs you to write every forwarding method by hand (decorator pattern).
interface Repository {
    fun get(id: String): String?
    fun put(id: String, value: String)
    fun size(): Int
}

class MapRepository : Repository {
    private val m = mutableMapOf<String, String>()
    override fun get(id: String) = m[id]
    override fun put(id: String, value: String) { m[id] = value }
    override fun size() = m.size
}

// Only override what you care about; the rest is forwarded to `inner`.
class LoggingRepository(private val inner: Repository) : Repository by inner {
    override fun put(id: String, value: String) {
        println("  PUT $id")
        inner.put(id, value)
    }
}

// ---------------------------------------------------------------------
// 5. Value classes: type-safe IDs with zero runtime overhead
// ---------------------------------------------------------------------
@JvmInline
value class UserId(val value: String)
@JvmInline
value class OrderId(val value: String)

fun loadOrder(user: UserId, order: OrderId) = "order ${order.value} of ${user.value}"
// loadOrder(OrderId("o1"), UserId("u1"))   ← compile error: arguments swapped. 🎉

// ---------------------------------------------------------------------
// 6. Java interop annotations (for when Java code calls YOUR Kotlin code)
// ---------------------------------------------------------------------
class Defaults {
    companion object {
        @JvmStatic fun create() = Defaults()      // Java: Defaults.create() instead of Defaults.Companion.create()
        @JvmField val VERSION = "1.0"              // Java: Defaults.VERSION as a real field
    }
    @JvmOverloads                                  // generates Java overloads for default args
    fun connect(host: String, port: Int = 443, tls: Boolean = true) = "$host:$port tls=$tls"

    @Throws(java.io.IOException::class)            // tells Java callers about checked exceptions
    fun read(): String = "data"
}

fun main() {
    println(Box(21).map { it * 2 }.value)
    println(maxOf3("pear", "apple", "zebra"))

    val responses: List<ApiResponse<Int>> = listOf(ApiResponse.Ok(1), ApiResponse.Err(404, "not found"))
    responses.forEach {
        when (it) {
            is ApiResponse.Ok -> println("ok ${it.data}")
            is ApiResponse.Err -> println("err ${it.code}")
        }
    }

    val mixed: List<Any> = listOf(1, "two", 3.0, "four")
    println(mixed.filterType<String>())
    println(mixed.filterIsInstance<Int>())

    val svc = Service()
    println("created service")
    println(svc.expensiveClient)   // initializes now
    println(svc.expensiveClient)   // cached
    svc.status = "running"
    println("configured=${svc.isConfigured()}")
    svc.config = "prod"
    println("configured=${svc.isConfigured()}")

    val repo = LoggingRepository(MapRepository())
    repo.put("a", "1")
    println("size=${repo.size()} get=${repo.get("a")}")

    println(loadOrder(UserId("u1"), OrderId("o1")))
    println(Defaults.create().connect("example.com"))

    // Using Java classes from Kotlin is seamless:
    val list = java.util.ArrayList<String>()   // no `new`
    list.add("x")
    val uuid = java.util.UUID.randomUUID().toString()
    val now = java.time.Instant.now()
    // getter/setter → property syntax: Java getName() is `.name` in Kotlin
    println("${list.size} ${uuid.length} ${now.epochSecond > 0}")
}

// NEXT: exercises/E07_Generics.kt
