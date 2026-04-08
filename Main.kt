fun main() {
    println("Welcome to the calculator program")
    val calculator = Calculator()
    var choice: Int = 0
    while (choice != 5){
        menu()
        choice = getInput()
        if (choice != 5) {
            menuHandler(choice, calculator)
        }
    }
    println("Goodbye")
}

fun menu() {
    println()
    println("What would you like to do:")
    println("1. Add")
    println("2. Subtract")
    println("3. Multiply")
    println("4. Divide")
    println("5. Exit")
} 

fun getInput(): Int {
    print("> ")
    while (true) {
        print("> ")
        val input = readln().toIntOrNull()

        if (input != null) {
            return input
        }

        println("Please enter a valid whole number.")
    }
}

fun getNumber(): Double {
    while (true) {
        print("> ")
        val input = readln().toDoubleOrNull()

        if (input != null) {
            return input
        }

        println("Please enter a valid number.")
    }
}

fun getNumbers(): Pair <Double, Double> {
    println("Enter the first number: ")
    val a = getNumber()
    println("Enter the second number: ")
    val b = getNumber()
    return Pair(a, b)
}

// add error handling
fun menuHandler(choice: Int, calculator: Calculator) {
    println()
    when (choice) {
        1 -> {
            val (a,b) = getNumbers()
            val result = calculator.add(a,b)
            println()
            println("Result: $result")
        }
        2 -> {
            val (a,b) = getNumbers()
            val result = calculator.subtract(a,b)
            println()
            println("Result: $result")
        }
        3 -> {
            val (a,b) = getNumbers()
            val result = calculator.multiply(a,b)
            println()
            println("Result: $result")
        }
        4 -> {
            val (a,b) = getNumbers()
            if (b == 0.0) {
                println("Cannot divide by 0")
                return
            }
            val result = calculator.divide(a,b)
            println()
            println("Result: $result")
        }
        else -> println("Invalid selection")
    }
}