// =====================================================================
// LESSON 04 — Collections & Lambdas
// You'll write this style of code every single day in a Kotlin backend.
// =====================================================================
package lessons.l04

data class Order(val id: Int, val customer: String, val amount: Double, val status: String)

val orders = listOf(
    Order(1, "alice", 120.0, "PAID"),
    Order(2, "bob", 35.5, "PENDING"),
    Order(3, "alice", 80.0, "PAID"),
    Order(4, "carol", 200.0, "CANCELLED"),
    Order(5, "bob", 60.0, "PAID"),
)

fun main() {
    readOnlyVsMutable()
    lambdas()
    transformations()
    grouping()
    sequences()
}

// ---------------------------------------------------------------------
// 1. Read-only vs mutable collections
// ---------------------------------------------------------------------
fun readOnlyVsMutable() {
    val names: List<String> = listOf("a", "b")       // read-only view: no add()
    val mutable: MutableList<String> = mutableListOf("a")
    mutable.add("b")
    mutable += "c"                                   // operator for add

    val map: Map<String, Int> = mapOf("one" to 1, "two" to 2)  // `to` creates a Pair
    val mmap = mutableMapOf<String, Int>()
    mmap["three"] = 3                                // Java: mmap.put("three", 3)
    println(map["one"])                              // Java: map.get("one")  → Int?

    val set = setOf(1, 2, 2, 3)                      // [1, 2, 3]
    println("$names $mutable $mmap $set")

    // Tip: expose List from your classes, keep MutableList private.
}

// ---------------------------------------------------------------------
// 2. Lambdas & higher-order functions
// ---------------------------------------------------------------------
fun lambdas() {
    // Lambda syntax: { params -> body }. Last expression is the return value.
    val square: (Int) -> Int = { x -> x * x }
    println(square(4))

    // Single parameter? Use implicit `it`.
    val isEven: (Int) -> Boolean = { it % 2 == 0 }
    println(isEven(3))

    // Trailing lambda: if the last param is a function, move it outside ().
    // Java: list.stream().filter(x -> x > 1).collect(...)
    val big = listOf(1, 2, 3).filter { it > 1 }
    println(big)

    // A function that takes a function
    fun repeatTimes(n: Int, action: (Int) -> Unit) {
        for (i in 1..n) action(i)
    }
    repeatTimes(3) { println("call #$it") }

    // Function references with ::
    fun double(x: Int) = x * 2
    println(listOf(1, 2, 3).map(::double))
    println(listOf("a", "bb").map(String::length))
}

// ---------------------------------------------------------------------
// 3. Transformations (no .stream() / .collect() needed!)
// ---------------------------------------------------------------------
fun transformations() {
    val paid = orders.filter { it.status == "PAID" }
    val ids = paid.map { it.id }
    val total = paid.sumOf { it.amount }
    println("paid ids=$ids total=$total")

    println(orders.any { it.amount > 150 })       // true
    println(orders.all { it.amount > 10 })        // true
    println(orders.none { it.customer == "dave" }) // true
    println(orders.count { it.status == "PAID" })  // 3

    println(orders.find { it.customer == "bob" })          // first or null
    println(orders.firstOrNull { it.amount > 1000 })       // null
    println(orders.maxByOrNull { it.amount }?.id)          // 4
    println(orders.sortedByDescending { it.amount }.take(2).map { it.id })

    // Chaining reads top-to-bottom like a pipeline
    val topCustomer = orders
        .filter { it.status == "PAID" }
        .groupBy { it.customer }
        .mapValues { (_, list) -> list.sumOf { it.amount } }  // destructure Map.Entry, ignore key with _
        .maxByOrNull { it.value }
        ?.key
    println("top customer: $topCustomer")

    // flatMap, zip, partition, chunked, windowed
    println(listOf(listOf(1, 2), listOf(3)).flatten())
    println(listOf("a", "b").zip(listOf(1, 2)))           // [(a, 1), (b, 2)]
    val (cheap, expensive) = orders.partition { it.amount < 100 }
    println("cheap=${cheap.size} expensive=${expensive.size}")
    println((1..7).chunked(3))                             // [[1,2,3],[4,5,6],[7]]
    println(orders.joinToString(separator = ", ", prefix = "[", postfix = "]") { "#${it.id}" })
}

// ---------------------------------------------------------------------
// 4. Grouping & building maps
// ---------------------------------------------------------------------
fun grouping() {
    val byStatus: Map<String, List<Order>> = orders.groupBy { it.status }
    println(byStatus.keys)

    val byId: Map<Int, Order> = orders.associateBy { it.id }  // id -> order
    println(byId[3]?.customer)

    val counts: Map<String, Int> = orders.groupingBy { it.customer }.eachCount()
    println(counts)

    val nameToAmount = orders.associate { it.customer to it.amount }  // last wins
    println(nameToAmount)
}

// ---------------------------------------------------------------------
// 5. Sequences — lazy evaluation (like Java Streams)
// ---------------------------------------------------------------------
// List operations are EAGER: each step creates a new list.
// For huge data or long chains, use asSequence() to process lazily.
fun sequences() {
    val result = (1..1_000_000).asSequence()
        .map { it * 2 }
        .filter { it % 3 == 0 }
        .take(5)
        .toList()            // terminal op triggers evaluation
    println(result)

    val fib = generateSequence(Pair(0, 1)) { (a, b) -> Pair(b, a + b) }
        .map { it.first }
        .take(10)
        .toList()
    println(fib)
}

// NEXT: exercises/E04_Collections.kt
