package org.dev.mp.lib

import kotlin.math.abs

data class Point(val x: Int, val y: Int) {

    fun abs(): Point = Point(abs(x), abs(y))

    fun flip(): Point = Point(y, x)

    fun manhattanDistance(other: Point) =
        abs(x - other.x) + abs(y - other.y)

    fun adjacent() = listOf(Point(x, y-1), Point(x+1, y), Point(x, y+1), Point(x-1, y))

    fun nextTo(direction: Direction) =
        when (direction) {
            Direction.UP -> Point(x, y - 1)
            Direction.DOWN -> Point(x, y + 1)
            Direction.LEFT -> Point(x - 1, y)
            Direction.RIGHT -> Point(x + 1, y)
        }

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

