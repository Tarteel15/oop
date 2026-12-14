open class GeometricObject(val color: String = "white", val filled: Boolean = false) {

    override fun toString(): String {
        return "GeometricObject: color = $color, filled = $filled"
    }
}

class Triangle(
    val side1: Double = 1.0,
    val side2: Double = 1.0,
    val side3: Double = 1.0
) : GeometricObject() {

    fun getArea(): Double {
        val s = (side1 + side2 + side3) / 2
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}

class Rectangle(
    val width: Double = 1.0,
    val height: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled) {

    fun getArea(): Double {
        return width * height
    }

    fun getPerimeter(): Double {
        return 2 * (width + height)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }
}

fun main() {
    val triangle = Triangle(3.0, 4.0, 5.0)
    println(triangle.toString())
    println("Area: ${triangle.getArea()}")
    println("Perimeter: ${triangle.getPerimeter()}")

    val rectangle = Rectangle(4.0, 5.0, "red", true)
    println(rectangle.toString())
    println("Area: ${rectangle.getArea()}")
    println("Perimeter: ${rectangle.getPerimeter()}")
}
