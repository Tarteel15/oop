abstract class Shape(var color: String) {

    abstract fun getArea(): Double

    override fun toString(): String {
        return "Shape: color = $color, area = ${getArea()}"
    }
}

class Rectangle(val length: Int, val width: Int, color: String) : Shape(color) {

    override fun getArea(): Double {
        return (length * width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle: length = $length, width = $width, area = ${getArea()}"
    }
}

class Triangle(val base: Int, val height: Int, color: String) : Shape(color) {

    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle: base = $base, height = $height, area = ${getArea()}"
    }
}

fun main() {
    val shapes = listOf(
        Rectangle(4, 5, "red"),
        Triangle(6, 3, "blue")
    )
    for (shape in shapes) {
        println(shape.toString())
    }
}
