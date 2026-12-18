
// Day 05 - Task 04
// Topic: List calculation functions

fun main() {

    // Create a list of marks
    val marks = (1..20).toList()

    // Calculate total marks
    val total = marks.sum()

    // Calculate average
    val average = total.toDouble() / marks.size

    // Find minimum and maximum marks
    val lowest = marks.minOrNull()
    val highest = marks.maxOrNull()

    // Display results
    println("All Marks: $marks")
    println("Total: $total")
    println("Average: ${String.format("%.3f", average)}")
    println("Lowest Marks: $lowest")
    println("Highest Marks: $highest")
}
