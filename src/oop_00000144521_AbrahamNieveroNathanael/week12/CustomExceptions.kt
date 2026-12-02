package oop_00000144521_AbrahamNieveroNathanael.week12

class InsufficientFundsException(
    val amount: Double,
    val balance: Double
) : Exception("Attempted $amount, balance: $balance")

class BankAccount(var balance: Double){
    fun withdraw(amount: Double){
        if (amount < 0){
            throw IllegalArgumentException("Amount must be possitive")
        }
        if (amount > balance){
            throw InsufficientFundsException(amount, balance)
        }
        balance -= amount
        println("Withdrawal succsesfull. Remaining balance: $balance")
    }
}