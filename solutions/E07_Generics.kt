package exercises.e07

class Stack<T> {
    private val items = ArrayDeque<T>()
    val size: Int get() = items.size
    fun isEmpty(): Boolean = items.isEmpty()
    fun push(item: T) { items.addLast(item) }
    fun pop(): T? = items.removeLastOrNull()
    fun peek(): T? = items.lastOrNull()
}

fun <K, V> Map<K, V>.invert(): Map<V, List<K>> =
    entries.groupBy({ it.value }, { it.key })

fun <T : Comparable<T>> List<T>.isSorted(): Boolean =
    zipWithNext().all { (a, b) -> a <= b }

class Cache<K, V>(private val loader: (K) -> V) {
    private val store = mutableMapOf<K, V>()
    var loadCount = 0
        private set

    fun get(key: K): V = store.getOrPut(key) {
        loadCount++
        loader(key)
    }
}

@JvmInline
value class Email(val value: String) {
    init {
        require("@" in value) { "invalid email: $value" }
    }
    val domain: String get() = value.substringAfter("@")
}

class CountingList<T>(private val inner: MutableList<T> = mutableListOf()) : MutableList<T> by inner {
    var addCount = 0
        private set

    override fun add(element: T): Boolean {
        addCount++
        return inner.add(element)
    }
}

class Settings {
    var loads = 0
        private set
    val connectionString: String by lazy {
        loads++
        "jdbc:postgresql://db:5432/jobs"
    }
}

inline fun <reified T> List<Any?>.countOf(): Int = count { it is T }
