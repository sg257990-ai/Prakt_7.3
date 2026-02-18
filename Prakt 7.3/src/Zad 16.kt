fun main() {
    try {
        println("Введите скорость первого:")
        var V1 = readln()!!.toDouble()
        println("Введите скорость второго:")
        var V2 = readln()!!.toDouble()
        println("Введите расстояние между ними:")
        var S = readln()!!.toDouble()
        println("Введите часы:")
        var t = readln()!!.toDouble()
        var V3 = V1 + V2
        var d = V3 * t
        var d2 = S - d
        if (d2 > 0) {
            println("Через $t ч. между ними будет: $d2 км")
        } else {
            var t2 = S / V3
            println("Они уже встретились через $t2 ч.")
        }
    } catch (e: NumberFormatException) {
        println("Введено не числовое значение")
    }
}
