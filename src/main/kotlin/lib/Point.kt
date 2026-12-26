package org.dev.mp.lib

data class Point(var x: Int, var y: Int) {

    fun abs(): Point = Point(kotlin.math.abs(x), kotlin.math.abs(y))

    fun flip(): Point = Point(y, x)

    override fun toString() = "($x,$y)"

    companion object {
        fun fromString(str: String): Point {
            val coords = str.split(",")
            return Point(coords[0].toInt(), coords[1].toInt())
        }
    }
}

operator fun Point.plus(other: Point) = Point(x + other.x, y + other.y)

operator fun Point.minus(other: Point) = Point(x - other.x, y - other.y)

operator fun Point.times(n: Int) = Point(x * n, y * n)

operator fun Point.div(n: Int) = Point(x / n, y / n)
