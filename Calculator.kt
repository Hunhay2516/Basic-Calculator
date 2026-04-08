class Calculator {
    fun add(a: Double, b:Double): Double {
        return a + b 
    }

    fun subtract(a: Double, b:Double): Double {
        return a - b
    }

    fun multiply(a: Double, b:Double): Double {
        return a * b
    }

    fun divide(a: Double, b:Double): Double {
        // if (b == 0) {
        //     println("cannot divide by 0")
        //     return 0.0
        // }
        return a / b
    }
}