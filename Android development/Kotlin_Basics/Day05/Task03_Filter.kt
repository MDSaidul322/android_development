
// Day 05 - Task 03
// Topic: Filtering even numbers

fun main() {

    // Create a list of numbers from 1 to 20
    val numbers = (1..20).toList()

    // Filter even numbers
    val evenNumbers = numbers.filter { it % 2 == 0 }

    // Display even numbers
    println("All Numbers: $numbers")
    println("Even Numbers: $evenNumbers")
}
