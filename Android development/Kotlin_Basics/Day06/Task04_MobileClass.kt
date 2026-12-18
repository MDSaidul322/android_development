
// Day 06 - Task 04
// Topic: Creating a Mobile Class

class Mobile(
    val brand: String,
    val price: Int,
    val ram: String
)

fun main() {

    // Create a Mobile object
    val mobile1 = Mobile(
        "Vivo",
        14500,
        "8 GB"
    )

    // Access object properties
    println("Brand: ${mobile1.brand}")
    println("Price: ${mobile1.price}")
    println("RAM: ${mobile1.ram}")
}
