package oop_00000144521_AbrahamNieveroNathanael.week12

fun divide(a: Int, b: Int): Int{
    try{
        return a / b
    } catch (e: ArithmeticException){
        println("error: ${e.message}")
        return -1
    } finally {
        println("Divison attempt finished")
    }
}

fun main(){
    println("=== Test Try As Expression ===")
    val inputString = "123A"

    val result: Int = try{
        Integer.parseInt(inputString)
    } catch (e: NumberFormatException) {
        -1
    }

    println("Hasil  parsing: $result")
}