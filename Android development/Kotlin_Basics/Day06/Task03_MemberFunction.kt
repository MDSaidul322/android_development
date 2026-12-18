
// Day 06 - Task 03
// Topic: Member Function

class Car(
    val brand: String,
    val model: String,
    val used: String
) {

    // Member function to show car details
    fun showDetails() {
        println("Brand: $brand")
        println("Model: $model")
        println("Used: $used")
        println("--------------------")
    }
}

fun main() {

    val car1 = Car("Toyota", "Corolla", "2 Years")
    val car2 = Car("Honda", "Civic", "1 Year")

    // Call member function using objects
    car1.showDetails()
    car2.showDetails()
}
