package exercises

import exercises.e03.*
import kotlin.test.*

class E03ClassesTest {
    @Test fun product() {
        val p = Product("encoder license", 2500)
        assertEquals(1, p.quantity)
        assertEquals(2500, p.totalCents)
        val more = p.copy(quantity = 4)
        assertEquals(10_000, more.totalCents)
        assertEquals(Product("encoder license", 2500, 4), more)
    }

    @Test fun bankAccount() {
        val acc = BankAccount("oscar")
        assertEquals(0, acc.balance)
        acc.deposit(100)
        assertEquals(100, acc.balance)
        assertFalse(acc.withdraw(500))
        assertFalse(acc.withdraw(-1))
        assertEquals(100, acc.balance)
        assertTrue(acc.withdraw(40))
        assertEquals(60, acc.balance)
        assertFailsWith<IllegalArgumentException> { acc.deposit(0) }
    }

    @Test fun notifiers() {
        val notifiers: List<Notifier> = listOf(EmailNotifier(), SmsNotifier())
        val sent = notifiers.map { it.send("oscar", "Your job has finished") }
        assertEquals(
            listOf("[EMAIL] to oscar: Your job has finished", "[SMS] to oscar: Your job h"),
            sent,
        )
    }

    @Test fun priority() {
        assertEquals(Priority.HIGH, Priority.fromLabel("high"))
        assertEquals(Priority.MEDIUM, Priority.fromLabel(" Medium "))
        assertEquals(Priority.LOW, Priority.fromLabel("urgent!!"))
        assertEquals(10, Priority.HIGH.weight)
    }

    @Test fun counter() {
        Counter.reset()
        assertEquals(1, Counter.increment())
        assertEquals(2, Counter.increment())
        Counter.reset()
        assertEquals(1, Counter.increment())
    }
}
