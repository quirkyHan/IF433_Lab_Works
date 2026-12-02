package oop_00000144521_AbrahamNieveroNathanael.week12

class insufficientFundsException(
    val amount: Double,
    val balance: Double
) : Exception("Attempted $amount, balance: $balance")