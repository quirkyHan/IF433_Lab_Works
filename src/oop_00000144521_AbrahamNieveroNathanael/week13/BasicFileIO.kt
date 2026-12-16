package oop_00000144521_AbrahamNieveroNathanael.week13
import java.io.File

fun main(){
    println("=== Test Write Text ===")
    val file = File("notes.txt")
    file.writeText("Line 1: Instalasi Sistem. \n")
    println("File berhasil dibuat dan ditulis")

    file.appendText("Line 2: Menambahkan konfigurasi baru. \n")
    println("Teks berhasil di append")
}
