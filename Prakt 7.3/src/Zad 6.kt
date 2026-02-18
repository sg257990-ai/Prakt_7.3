fun main() {
    try {
        println("Введите время:")
        var time = readln()!!.toDouble()
        println("Введите постоянное ускорение:")
        var speed = readln()!!.toDouble()
        println("Введите скорость в начальный момент времени:")
        var V = readln()!!.toDouble()
        val d = V * time + (speed * time * time) / 2
        println("За все время тело прошло $d м.")
        if (speed > 0) {
            println("Ускоренное движение")
        } else if (speed < 0) {
            println("Замедленное движение")
        } else {
            println("Равномерное движение")
        }
        val fd = V + speed * time
        println("Конечная скорость: $fd")
    } catch(e: NumberFormatException) {
        println("Введено не числовое значение")
    }
}