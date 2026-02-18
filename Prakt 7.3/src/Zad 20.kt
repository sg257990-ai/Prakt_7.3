fun main() {
    try {
        print("Выберите вариант (a, б, в, г): ")
        val v = readln()
        print("Введите x: ")
        val x = readln().toDouble()
        var y = 0.0
        when (v) {
            "а" -> when {
                x == -1.0 || x == 1.0 -> y = 0.0
                x > -1 && x <= 0 -> y = 1.0 + x
                x > 0 && x <= 1 -> y = 1.0 - x
                x > 1 -> y = x - 1
            }
            "б" -> when {
                x == -1.0 -> y = 0.0
                x > -1 && x <= 0 -> y = 1 + x
                x <= 3 && x > 0 -> y = 1.0
                x > 3 && x <= 4 -> y = 1 - x
                else -> println("Таких не знаем")
            }
            "в" -> when {
                x >= -1 && x <= 0 -> y = 1 + x
                x > 0 && x <= 1 -> y = 0.8 - x
                x > 0.8 && x <= 3 -> y = x / 3
                x > 3 -> y = 1.0
            }
            "г" -> when {
                x <= 0 && x >= -1 -> y = 1 + x
                x > 0 -> y = 1.0
                x > 2 -> y = 1 + x / 3
            }
            else -> {
                println("Таких не знаем")
                return
            }
        }
        println("y = $y")
    }
    catch (e: NumberFormatException) {
        println("Неправильный формат ввода")
    }
}