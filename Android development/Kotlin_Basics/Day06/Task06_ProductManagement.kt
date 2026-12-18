
// Day 06 - Task 06
// Project: Product Management System

class Product(
    val name: String,
    var price: Int,
    var quantity: Int
) {

    // Calculate total product price
    fun calculateTotalPrice(): Int {
        return price * quantity
    }

    // Display product information
    fun showDetails() {
        println("Name: $name")
        println("Price: $price BDT")
        println("Quantity: $quantity")
        println("Total Price: ${calculateTotalPrice()} BDT")
        println("------------------------")
    }
}

fun main() {

    // Create three Product objects
    val product1 = Product("Basmati Rice", 1500, 2)
    val product2 = Product("Oil", 185, 5)
    val product3 = Product("Dal", 110, 10)

    // Display product details
    product1.showDetails()
    product2.showDetails()
    product3.showDetails()
}
