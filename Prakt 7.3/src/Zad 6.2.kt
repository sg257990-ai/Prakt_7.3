fun main() {
    println("Введите трёхзначное число:")
    try {
        val input = readLine() ?: ""
        val k = input.toInt()
        if (k < 0) {
            println("Ошибка: число должно быть положительным")
        }
        else
        when {
            k !in 100..999 -> println("Ошибка: число должно быть трёхзначным (от 100 до 999)")
            else -> {
                val a = k / 100
                val b = (k / 10) % 10
                val c = k % 10
                println("Цифры числа: $a, $b, $c")
                when {
                    a < b && b < c -> println("Цифры образуют возрастающую последовательность")
                    a > b && b > c -> println("Цифры образуют убывающую последовательность")
                    else -> println("Цифры не упорядочены")
                }
            }
        }
    } catch (e: NumberFormatException) {
        println("Ошибка: нужно ввести целое число")
    }
}