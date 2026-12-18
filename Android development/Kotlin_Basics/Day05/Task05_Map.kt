
// Day 05 - Task 05
// Topic: Map and Key-Value pairs

fun main() {

    // Create a student information map
    val student = mapOf(
        "Name" to "Saidul Islam",
        "ID" to "250016",
        "Department" to "CSE",
        "Semester" to "2nd"
    )

    // Display complete student information
    println("Student Information: $student")

    // Access individual values using keys
    println("Name: ${student["Name"]}")
    println("ID: ${student["ID"]}")
    println("Department: ${student["Department"]}")
    println("Semester: ${student["Semester"]}")
}
