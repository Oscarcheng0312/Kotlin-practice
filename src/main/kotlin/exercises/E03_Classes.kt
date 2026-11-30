package exercises.e03

// =====================================================================
// EXERCISES 03 — Classes  (after lessons/L03_Classes.kt)
// Check: ./gradlew test --tests "exercises.E03*"
// =====================================================================

// 1. A Product data class. `quantity` should default to 1.
//    `totalCents` is a COMPUTED property (custom getter): priceCents * quantity.
data class Product(val name: String, val priceCents: Long, val quantity: Int = 1) {
    val totalCents: Long get() = TODO()
}

// 2. BankAccount
//    - `balance` starts at 0, can be READ from outside but only CHANGED inside
//      the class. Hint: `var balance: Long = 0` + `private set`
//    - deposit(amount): throws IllegalArgumentException if amount <= 0 (use require)
//    - withdraw(amount): returns false (and changes nothing) if amount <= 0
//      or amount > balance; otherwise subtracts and returns true
class BankAccount(val owner: String) {
    val balance: Long get() = TODO("replace this with a var that has a private setter")

    fun deposit(amount: Long) { TODO() }

    fun withdraw(amount: Long): Boolean = TODO()
}

// 3. Interfaces with default methods
//    Notifier.send by default returns "[<channel>] to <to>: <message>"
//    - EmailNotifier: channel "EMAIL", uses the default send
//    - SmsNotifier:   channel "SMS", overrides send so the message is cut to
//      at most 10 chars (hint: message.take(10))
interface Notifier {
    val channel: String
    fun send(to: String, message: String): String = TODO()
}

class EmailNotifier : Notifier {
    override val channel: String get() = TODO()
}

class SmsNotifier : Notifier {
    override val channel: String get() = TODO()
    // TODO: override send
}

// 4. Enum with a companion object factory.
//    fromLabel("high"), fromLabel(" HIGH ") -> HIGH. Unknown labels -> LOW.
//    Hint: Priority.entries, String.equals(other, ignoreCase = true)
enum class Priority(val weight: Int) {
    LOW(1), MEDIUM(5), HIGH(10);

    companion object {
        fun fromLabel(label: String): Priority = TODO()
    }
}

// 5. A singleton counter. increment() returns the new value; reset() sets it to 0.
object Counter {
    fun increment(): Int = TODO()
    fun reset() { TODO() }
}
