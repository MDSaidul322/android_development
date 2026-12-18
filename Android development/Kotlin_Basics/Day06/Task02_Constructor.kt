
// Day 06 - Task 02
// Topic: Primary Constructor and Object Creation

class Car(
    val brand: String,
    val model: String,
    val used: String
) {

    // Display car information
    fun displayInfo() {
        println("Brand: $brand")
        println("Model: $model")
        println("Used: $used")
        println("--------------------")
    }
}

fun main() {

    // Create two Car objects
    val car1 = Car("Toyota", "Corolla", "2 Years")
    val car2 = Car("Honda", "Civic", "1 Year")

    // Display information
    car1.displayInfo()
    car2.displayInfo()
}
