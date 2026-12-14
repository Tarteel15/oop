class BankAccount(val accountID: String, var balance: Double) {

    constructor(accountID: String) : this(accountID, 0.0)

    constructor() : this("", 0.0)

    fun deposit(amount: Double) {
        balance += amount
        println("Deposited ${format(amount)} -> New balance: ${format(balance)}")
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance -= amount
            println("Withdrew ${format(amount)} -> New balance: ${format(balance)}")
        } else {
            println("Error: Insufficient balance to withdraw ${format(amount)}")
        }
    }
}

private fun format(value: Double): String {
    return if (value == value.toLong().toDouble()) value.toLong().toString() else value.toString()
}

fun main() {
    val account = BankAccount("ACC-101", 1000.0)
    println("Account ${account.accountID} created with balance: ${format(account.balance)}")
    account.deposit(500.0)
    account.withdraw(400.0)
    account.withdraw(2000.0)
}
