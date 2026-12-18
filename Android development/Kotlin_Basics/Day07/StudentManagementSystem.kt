
// Day 07
// Project: Student Management System
// Topics: Class, List, Functions, Search, Loop and Conditions

class Student(
    val id: Int,
    val name: String,
    val department: String,
    val semester: Int,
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

    // Calculate grade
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
    fun showInfo() {
        println("ID: $id")
        println("Name: $name")
        println("Department: $department")
        println("Semester: $semester")
        println("Marks: $marks")
        println("Total Marks: ${calculateTotal()}")
        println("Average: ${"%.2f".format(calculateAverage())}")
        println("Grade: ${calculateGrade()}")
        println("--------------------------------")
    }
}

// Search student by ID
fun searchStudent(students: List<Student>, searchId: Int) {

    val student = students.find { it.id == searchId }

    if (student != null) {
        println("Student Found:")
        student.showInfo()
    } else {
        println("Student not found!")
    }
}

// Search students by Department
fun searchDepartment(students: List<Student>, department: String) {

    val result = students.filter {
        it.department.equals(department, ignoreCase = true)
    }

    if (result.isNotEmpty()) {
        println("Students of $department Department:")

        result.forEach {
            it.showInfo()
        }
    } else {
        println("No student found in this department!")
    }
}

// Display all students
fun showAllStudents(students: List<Student>) {

    println("All Student Information")

    students.forEach {
        it.showInfo()
    }
}

// Find student with the highest average
fun findTopStudent(students: List<Student>) {

    val topStudent = students.maxByOrNull {
        it.calculateAverage()
    }

    if (topStudent != null) {
        println("Top Student:")
        topStudent.showInfo()
    } else {
        println("No student available!")
    }
}

fun main() {

    // Create student objects
    val students = listOf(
        Student(250016, "Saidul Islam", "CSE", 2,
            listOf(85, 75, 90, 80)),

        Student(250017, "Najim", "CSE", 2,
            listOf(70, 80, 75, 85)),

        Student(250018, "Rahim", "EEE", 2,
            listOf(60, 65, 70, 75)),

        Student(250019, "Karim", "CSE", 2,
            listOf(90, 95, 85, 92))
    )

    // 1. Display all students
    showAllStudents(students)

    // 2. Search student by ID
    searchStudent(students, 250016)

    // 3. Search students by Department
    searchDepartment(students, "CSE")

    // 4. Find the top student
    findTopStudent(students)
}
