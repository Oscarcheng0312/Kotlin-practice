package exercises.e07

// =====================================================================
// EXERCISES 07 — Generics, delegation, value classes
// (after lessons/L07_GenericsDelegationInterop.kt)
// Check: ./gradlew test --tests "exercises.E07*"
// =====================================================================

// 1. A generic stack. pop()/peek() return null when empty.
//    Hint: back it with a private ArrayDeque<T>()
class Stack<T> {
    val size: Int get() = TODO()
    fun isEmpty(): Boolean = TODO()
    fun push(item: T) { TODO() }
    fun pop(): T? = TODO()
    fun peek(): T? = TODO()
}

// 2. Invert a map: values become keys, mapped to the list of original keys.
//    {a=1, b=2, c=1} -> {1=[a, c], 2=[b]}
//    Hint: entries.groupBy(keySelector, valueTransform)
fun <K, V> Map<K, V>.invert(): Map<V, List<K>> = TODO()

// 3. True if the list is in ascending order. Works for any Comparable type.
//    Hint: zipWithNext()
fun <T : Comparable<T>> List<T>.isSorted(): Boolean = TODO()

// 4. A memoizing cache. get(key) calls `loader` only the first time for each key.
//    `loadCount` = how many times loader was actually called (read-only from outside).
//    Hint: MutableMap.getOrPut
class Cache<K, V>(private val loader: (K) -> V) {
    val loadCount: Int get() = TODO()
    fun get(key: K): V = TODO()
}

// 5. A value class. Constructing it with a string without "@" must throw
//    IllegalArgumentException. `domain` = the part after "@".
@JvmInline
value class Email(val value: String) {
    // TODO: init { require(...) }
    val domain: String get() = TODO()
}

// 6. Class delegation: a MutableList that counts how many times add(element) was called.
//    Use `: MutableList<T> by inner` and only override add(element: T).
class CountingList<T>(private val inner: MutableList<T> = mutableListOf()) {
    val addCount: Int get() = TODO()
    // TODO: implement MutableList<T> by delegation and override add
    fun add(element: T): Boolean = TODO()
    val size: Int get() = TODO("delete me once you delegate to inner")
    operator fun get(index: Int): T = TODO("delete me once you delegate to inner")
}

// 7. `connectionString` must be computed lazily — only on first access —
//    and `loads` counts how many times it was computed (should end up 1 at most).
//    Value: "jdbc:postgresql://db:5432/jobs"
class Settings {
    val loads: Int get() = TODO()
    val connectionString: String get() = TODO("use `by lazy`")
}

// 8. Count elements of type T in the list using inline + reified.
//    listOf(1, "a", 2).countOf<Int>() -> 2
inline fun <reified T> List<Any?>.countOf(): Int = TODO()
