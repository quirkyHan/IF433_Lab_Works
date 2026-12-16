package oop_00000144521_AbrahamNieveroNathanael.week13
import java.io.File


fun main(){
    println("=== Test Unsafe REsource Handling ===")
    val unsafeFile = File("unsafe.txt")

    val writer = unsafeFile.printWriter()

    writer.println("Log 1: Membuka koneksi database...")
    writer.println("Log 2: Menulis data pengguna...")

    writer.close()
    println("Proses penulisan unsafe selesai")
}