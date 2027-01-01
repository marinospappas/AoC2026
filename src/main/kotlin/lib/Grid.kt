package org.dev.mp.lib

class Grid<T> {

    constructor(strings: List<String>, fromChar: (Char) -> T) {
        for (y: Int in 0..strings.lastIndex)
            for (x: Int in 0..strings[y].lastIndex)
                data[Point(x, y)] = fromChar(strings[y][x])
        size = Pair(strings[0].lastIndex, strings.lastIndex)
    }

    constructor(dataMap: Map<Point, T>, sizeXY: Pair<Int, Int>) {
        dataMap.forEach { (point, d) -> data[point] = d }
        size = sizeXY
    }

    val data: MutableMap<Point, T> = mutableMapOf()
    val size: Pair<Int,Int>

    operator fun get(p: Point): T? = data[Point(p.x, p.y)]

    operator fun get(x: Int, y: Int): T? = data[Point(x, y)]

    operator fun set(x: Int, y: Int, d: T) {
        data[Point(x, y)] = d
    }

    fun printGrid() {
        print("   ")
        for (i: Int in 0..size.first)
            print(if (i % 10 == 0) i / 10 else " ")
        println()
        print("   ")
        for (i: Int in 0..size.first)
            print(i % 10)
        println()
        for (y: Int in 0..size.second) {
            print ("${if (y % 10 == 0) String.format("%02d", y % 100) else (" " + (y % 10))} ")
            for (x: Int in 0..size.first)
                print(data[Point(x, y)] ?: EMPTY)
            println()
        }
    }

    fun hasDataKey(point: Point): Boolean = data.containsKey(point)

    fun getDataPoints(): List<T> = data.values.toList()
    fun getDataKeys() : List<Point> = data.keys.toList()

    override fun equals(other: Any?): Boolean {
        if (other == null) return false
        if (other !is Grid<T>) return false
        return data == other.data && size == other.size
    }

    companion object {
        const val EMPTY = '.'
    }

    override fun hashCode(): Int {
        var result = data.hashCode()
        result = 31 * result + size.hashCode()
        return result
    }
}