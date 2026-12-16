package oop_00000144521_AbrahamNieveroNathanael.week13

import java.io.File
import java.io.FileNotFoundException

data class Student(val name: String, val age: Int, val gpa: Double)

fun Student.toCsv(): String = "$name,$age,$gpa"

fun fromCsv(line: String): Student{
    val parts = line.split(",")
    return Student(parts[0], parts[1].toInt(), parts[2].toDouble())
}

fun saveStudents(students: List<Student>, path: String) {
    File(path).writeText(students.joinToString("\n"){it.toCsv()})
}

fun loadStudents(path: String): List<Student>{
    return try{
        File(path).readLines().map {fromCsv(it)}
    } catch(e: FileNotFoundException){
        println("Error: File tidak ditemukan")
        emptyList()
    }
}

fun main(){
    val students = listOf(
        Student("shizuku", 17, 3.88),
        Student("Kaori", 18, 3.67)
    )
    saveStudents(students, "students.csv")

    val loaded = loadStudents("students.csv")
    println("=== Loaded Student Data ===")
    loaded.forEach{println(it)}
}