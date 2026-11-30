package exercises.e03

data class Product(val name: String, val priceCents: Long, val quantity: Int = 1) {
    val totalCents: Long get() = priceCents * quantity
}

class BankAccount(val owner: String) {
    var balance: Long = 0
        private set

    fun deposit(amount: Long) {
        require(amount > 0) { "deposit must be positive" }
        balance += amount
    }

    fun withdraw(amount: Long): Boolean {
        if (amount <= 0 || amount > balance) return false
        balance -= amount
        return true
    }
}

interface Notifier {
    val channel: String
    fun send(to: String, message: String): String = "[$channel] to $to: $message"
}

class EmailNotifier : Notifier {
    override val channel = "EMAIL"
}

class SmsNotifier : Notifier {
    override val channel = "SMS"
    override fun send(to: String, message: String): String =
        "[$channel] to $to: ${message.take(10)}"
}

enum class Priority(val weight: Int) {
    LOW(1), MEDIUM(5), HIGH(10);

    companion object {
        fun fromLabel(label: String): Priority =
            entries.firstOrNull { it.name.equals(label.trim(), ignoreCase = true) } ?: LOW
    }
}

object Counter {
    private var count = 0
    fun increment(): Int = ++count
    fun reset() { count = 0 }
}
