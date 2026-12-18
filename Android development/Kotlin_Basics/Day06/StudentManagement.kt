
// Day 06 - Practical Project
// Project: Student Management System

class Student(
    val name: String,
    val roll: Int,
    val marks: List<Int>
) {

    // Calculate total marks
    fun calculateTotal(): Int {
        return marks.sum()
    }

    // Calculate average marks
    fun calculateAverage(): Double {
        return if (marks.isNotEmpty()) {
            calculateTotal().toDouble() / marks.size
        } else {
            0.0
        }
    }

    // Calculate student grade
    fun calculateGrade(): String {
        val average = calculateAverage()

        return when {
            average >= 80 -> "A+"
            average >= 70 -> "A"
            average >= 60 -> "A-"
            average >= 50 -> "B"
            average >= 40 -> "C"
            average >= 33 -> "D"
            else -> "F"
        }
    }

    // Display student information
    fun displayInfo() {
        println("Name: $name")
        println("Roll: $roll")
        println("Marks: $marks")
        println("Total: ${calculateTotal()}")
        println("Average: ${calculateAverage()}")
        println("Grade: ${calculateGrade()}")
        println("------------------------")
    }
}

fun main() {

    // Create student objects
    val student1 = Student(
        "Saidul",
        250016,
        listOf(50, 60, 70, 85)
    )

    val student2 = Student(
        "Najim",
        250017,
        listOf(85, 95, 75, 60)
    )

    // Display student information
    student1.displayInfo()
    student2.displayInfo()
}
