
// Day 06 - Task 01
// Topic: Class, Properties and Member Function

class Car(
    val brand: String,
    val model: String,
    val year: Int
) {

    // Display car information
    fun displayInfo() {
        println("Brand: $brand")
        println("Model: $model")
        println("Year: $year")
        println("--------------------")
    }
}

fun main() {

    // Create four Car objects
    val car1 = Car("Toyota", "Corolla", 2022)
    val car2 = Car("Honda", "Civic", 2023)
    val car3 = Car("Hyundai", "Elantra", 2021)
    val car4 = Car("Mazda", "Mazda3", 2020)

    // Display information
    car1.displayInfo()
    car2.displayInfo()
    car3.displayInfo()
    car4.displayInfo()
}
