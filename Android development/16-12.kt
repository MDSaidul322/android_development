fun calculateTotal(marks: List<Int>): Int{
    var total = 0
    for(mark in marks){
        total += mark
    }
    return total
}

fun calculateAverage(total: Int, subjects: Int): Double{
    return total.toDouble() / subjects
}

fun calculateGrade(average: Double): String{
    return when{
        average >= 80 -> "A+"
        average >= 70 -> "A"
        average >= 60 -> "A-"
        average >= 50 -> "B"
        average >= 40 -> "C"
        average >= 33 -> "D"
        else -> "F"
    }
}

fun main(){
    
    
    println("Enter your subject wise marks: ")
    val marks = readln().trim().split(" ").filter{it.isNotEmpty()}.map {it.toInt()}
    
    
    val total = calculateTotal(marks)
    val average = calculateAverage(total, marks.size)
    val grade = calculateGrade(average)

    println("Total Marks: $total")
    println("Average: ${String.format("%.3f", average)}")
    println("Grade: $grade")


    val highest = marks.maxOrNull()

    val lowest = marks.minOrNull()

    val passedHigh = marks.filter { it >= 80 }

    val sortedMarks = marks.sorted()

    println("All Marks: $marks")

    println("Highest Marks: $highest")

    println("Lowest Marks: $lowest")

    println("Marks 80 or Above: $passedHigh")

    println("Count of High Marks: ${passedHigh.size}")

    println("Sorted Marks: $sortedMarks")
}
