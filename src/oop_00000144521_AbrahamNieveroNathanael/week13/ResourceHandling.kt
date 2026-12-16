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

    println("\n ==== Test Safe Resource Handling ===")
    val safeFile = File("safe_logs.txt")
    safeFile.printWriter().use{
        out -> for (i in 1..100){
            out.println("Safe log entry #$i: system status ok")
        }
    }
    println("100 baris log berhasil di generate dengan sangat aman")

    println("\n === Test Buffered Reader ===")
    safeFile.bufferedReader().use{ reader ->
        reader.lineSequence().take(5).forEach {
                line -> println("Stream read : $line")
        }
    }

}