
// Day 06 - Task 05
// Topic: Mobile Class with Member Function

class Mobile(
    val brand: String,
    val price: Int,
    val ram: String
) {

    // Display mobile information
    fun showDetails() {
        println("Brand: $brand")
        println("Price: $price BDT")
        println("RAM: $ram")
        println("--------------------")
    }
}

fun main() {

    // Create two Mobile objects
    val mobile1 = Mobile("Vivo", 14500, "8 GB")
    val mobile2 = Mobile("Redmi", 17555, "16 GB")

    // Display mobile details
    mobile1.showDetails()
    mobile2.showDetails()
}
