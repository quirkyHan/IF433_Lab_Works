package oop_00000144521_AbrahamNieveroNathanael.week12

fun main(){
    println("=== Test Runcatching ===")
    val result: Result<Int> = runCatching{
        "42X".toInt()
    }
}