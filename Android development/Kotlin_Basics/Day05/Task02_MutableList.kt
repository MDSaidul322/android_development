
// Day 05 - Task 02
// Topic: MutableList, add() and remove()

fun main() {

    // Create a mutable list of names
    val names = mutableListOf("Saidul", "Islam", "Khalid")

    // Add a new name
    names.add("Najim")

    // Remove a name
    names.remove("Islam")

    // Display updated list
    println("Updated Names: $names")
}
