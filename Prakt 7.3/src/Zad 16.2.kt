import kotlin.math.max
import kotlin.math.min

fun main() {
    try {
        print("\nВведите коэффициент a: ")
        val a = readLine()?.toDouble() ?: 0.0
        print("Введите коэффициент b: ")
        val b = readLine()?.toDouble() ?: 0.0
        print("Введите коэффициент c: ")
        val c = readLine()?.toDouble() ?: 0.0
        print("Введите левую границу отрезка u: ")
        val u = readLine()?.toDouble() ?: 0.0
        print("Введите правую границу отрезка v: ")
        val v = readLine()?.toDouble() ?: 0.0

        if (u > v) {
            println("Ошибка: левая граница должна быть меньше или равна правой")
            return
        }
        println("Исследуемая функция: y = ${a}x² + ${b}x + $c")
        println("Отрезок: [$u, $v]")
        val fu = a * u * u + b * u + c
        val fv = a * v * v + b * v + c
        var minValue = min(fu, fv)
        var maxValue = max(fu, fv)
        println("Значения на концах отрезка:")
        println("f($u) = $fu")
        println("f($v) = $fv")
        if (a != 0.0) {
            val xVertex = -b / (2 * a)
            println("Вершина параболы в точке x = $xVertex")

            if (xVertex in u..v) {
                val fVertex = a * xVertex * xVertex + b * xVertex + c
                println("Вершина попадает в отрезок")
                println("Значение в вершине: f($xVertex) = $fVertex")
                minValue = min(minValue, fVertex)
                maxValue = max(maxValue, fVertex)

                when {
                    a > 0 -> {
                        println("Так как a > 0, вершина является точкой минимума")
                        if (fVertex == minValue)
                            println("Минимум достигается в вершине")
                        else
                            println("Минимум достигается на конце отрезка")
                    }
                    a < 0 -> {
                        println("Так как a < 0, вершина является точкой максимума")
                        if (fVertex == maxValue)
                            println("Максимум достигается в вершине")
                        else
                            println("Максимум достигается на конце отрезка")
                    }
                }
            } else {
                println("Вершина НЕ попадает в отрезок")
                println("Экстремум функции находится вне исследуемого интервала")
            }
        } else {
            println("Функция линейная (a = 0)")
            println("Минимум и максимум достигаются на концах отрезка")
        }
        println("📍 Минимальное значение: $minValue")
        println("📍 Максимальное значение: $maxValue")
    }

    catch (e: NumberFormatException) {
        println("Введено не числовое значение")
    }
}