open class Account(val accountNumber: String, var ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double = balance

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit: $amount to account $accountNumber. New balance: $balance")
        } else {
            println("Deposit failed: amount must be > 0")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdraw: $amount from account $accountNumber. New balance: $balance")
        } else {
            println("Withdraw failed for account $accountNumber: insufficient funds or invalid amount")
        }
    }

    fun printInfo() {
        println("Account info -- Number: $accountNumber, Owner: $ownerName, Balance: ${getBalance()}")
    }
}

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Withdraw failed: limit is 500 per transaction for savings accounts (tried: $amount)")
            return
        }
        super.withdraw(amount)
    }
}

class VIPAccount(accountNumber: String, ownerName: String, private val transactionFee: Double = 2.0) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("Withdraw failed: amount must be > 0")
            return
        }
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("(Included transaction fee of $transactionFee)")
        } else {
            println("Withdraw failed for account $accountNumber: insufficient funds for amount + fee (needed: $totalAmount)")
        }
    }
}

fun main() {
    val acc1 = SavingsAccount("S101", "George G.")
    val acc2 = VIPAccount("V202", "Mariam A.")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    println("-----")

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

    println("Polymorphism test")
    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}
