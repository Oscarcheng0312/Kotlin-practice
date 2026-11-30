// =====================================================================
// LESSON 03 — Classes, Objects, Interfaces
// =====================================================================
package lessons.l03

// ---------------------------------------------------------------------
// 1. Primary constructor + properties in ONE line
// ---------------------------------------------------------------------
// Java equivalent: class with 2 private final fields, constructor,
// 2 getters, 1 setter. Kotlin generates getters/setters for you.
class Person(val name: String, var age: Int) {
    // init block runs as part of the primary constructor
    init {
        require(age >= 0) { "age must be >= 0" }
    }

    // Computed property (custom getter) — no backing field
    val isAdult: Boolean
        get() = age >= 18

    // Secondary constructor (rarely needed thanks to default args)
    constructor(name: String) : this(name, 0)

    fun birthday() { age++ }
}

// ---------------------------------------------------------------------
// 2. Data classes — equals/hashCode/toString/copy/componentN for free
// ---------------------------------------------------------------------
// Like a Java `record`, but with `copy()` and optional `var`.
data class Point(val x: Int, val y: Int = 0)

// ---------------------------------------------------------------------
// 3. Inheritance: classes and methods are FINAL by default.
//    Use `open` to allow subclassing/overriding. (Opposite of Java!)
// ---------------------------------------------------------------------
open class Animal(val name: String) {
    open fun sound(): String = "..."
    fun describe() = "$name says ${sound()}"   // final: can't be overridden
}

class Dog(name: String) : Animal(name) {       // `: Base(args)` = extends
    override fun sound() = "Woof"              // `override` is mandatory
}

// Abstract classes work like Java's
abstract class Shape {
    abstract fun area(): Double
}
class Circle(private val r: Double) : Shape() {
    override fun area() = Math.PI * r * r
}

// ---------------------------------------------------------------------
// 4. Interfaces (can have default implementations and abstract properties)
// ---------------------------------------------------------------------
interface Storage {
    val name: String                    // abstract property
    fun save(key: String, value: String)
    fun describe() = "Storage($name)"   // default method
}

class MemoryStorage : Storage {         // `: Interface` = implements (no parens)
    private val data = mutableMapOf<String, String>()
    override val name = "memory"
    override fun save(key: String, value: String) { data[key] = value }
}

// ---------------------------------------------------------------------
// 5. object = singleton (no more getInstance() boilerplate)
// ---------------------------------------------------------------------
object IdGenerator {
    private var counter = 0
    fun next(): Int = ++counter
}

// ---------------------------------------------------------------------
// 6. companion object = where Java `static` members go
// ---------------------------------------------------------------------
class Job private constructor(val id: String) {   // private constructor
    companion object {
        const val PREFIX = "job-"
        // Factory method. Call it as Job.create()
        fun create(): Job = Job(PREFIX + IdGenerator.next())
    }
}

// ---------------------------------------------------------------------
// 7. enum class (can have properties and methods)
// ---------------------------------------------------------------------
enum class Resolution(val width: Int, val height: Int) {
    SD(640, 480), HD(1280, 720), FHD(1920, 1080), UHD(3840, 2160);

    val pixels: Int get() = width * height
}

// ---------------------------------------------------------------------
// 8. Visibility modifiers
//   public (DEFAULT in Kotlin! Java default is package-private)
//   private   - inside the class / file
//   protected - class + subclasses
//   internal  - anywhere in the same module (Gradle module)
// ---------------------------------------------------------------------
internal class InternalHelper

fun main() {
    val p = Person("Oscar", 25)
    p.age = 26                  // calls setter (Java: p.setAge(26))
    println("${p.name} ${p.age} adult=${p.isAdult}")   // getters
    println(Person("Baby").age)

    val a = Point(1, 2)
    val b = Point(1, 2)
    println(a)                  // Point(x=1, y=2)  — readable toString
    println(a == b)             // true             — structural equals
    val moved = a.copy(y = 10)  // copy with changes (immutability-friendly)
    val (x, y) = moved          // destructuring
    println("x=$x y=$y")

    val animals: List<Animal> = listOf(Dog("Rex"), Animal("Generic"))
    animals.forEach { println(it.describe()) }
    println("circle area = ${"%.2f".format(Circle(1.0).area())}")

    val storage: Storage = MemoryStorage()
    storage.save("k", "v")
    println(storage.describe())

    println(Job.create().id)
    println(Job.create().id)

    println(Resolution.FHD.pixels)
    println(Resolution.valueOf("HD"))
    Resolution.entries.forEach { print("${it.name} ") }  // .entries > .values()
    println()

    // No `new` keyword!
    val sb = StringBuilder()   // Java: new StringBuilder()
    sb.append("done")
    println(sb)
}

// NEXT: exercises/E03_Classes.kt
