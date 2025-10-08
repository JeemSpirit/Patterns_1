import kotlin.random.Random

interface Shape: Cloneable {
    val name: String
    val cells: Int

    public override fun clone(): Shape
}

class Square(override  val  cells: Int = 4): Shape {
    override val name = "Square"
    override fun  clone(): Shape = Square(cells)
    override fun toString() = "$name with $cells cells"
}

class Line(override val cells: Int = 4): Shape {
    override val name = "Line"
    override  fun clone(): Shape = Line(cells)
    override fun toString() = "$name with $cells cells"
}

class SuperSquare : Shape {
    override val name = "SuperSquare"
    override val cells = 9
    override fun clone(): Shape = SuperSquare()
    override fun toString() = "$name with $cells cells"
}

class SuperLine : Shape {
    override val name = "SuperLine"
    override val cells = 10
    override fun clone(): Shape = SuperLine()
    override fun toString() = "$name with $cells cells"
}

abstract class ShapeFactory() {
    abstract fun createShape(): Shape
}

class RandomShapeFactory: ShapeFactory() {
    private val shapes = listOf(
        Square(),
        Line(),
        SuperSquare(),
        SuperLine()
    )

    override fun createShape(): Shape {
        return shapes.random().clone()
    }
}

fun main() {
    val factory = RandomShapeFactory()

    repeat(5) {
        val shape = factory.createShape()
        println("Generated: $shape")
    }
}