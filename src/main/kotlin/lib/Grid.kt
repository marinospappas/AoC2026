package org.dev.mp.lib

class Grid {

    constructor(strings: List<String>) {
        for (y: Int in 0..strings.lastIndex)
            for (x: Int in 0..strings[y].lastIndex)
                if (strings[y][x] != EMPTY)
                    data[Point(x, y)] = strings[y][x]
        size = Pair(strings[0].lastIndex, strings.lastIndex)
    }

    constructor(dataMap: Map<Point, Char>, sizeXY: Pair<Int, Int>) {
        dataMap.forEach { point, ch -> data[point] = ch }
        size = sizeXY
    }

    private val data: MutableMap<Point, Char> = mutableMapOf()
    val size: Pair<Int,Int>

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

    fun getDataPoints(): List<Char> = data.values.toList()
    fun getDataKeys() : List<Point> = data.keys.toList()

    companion object {
        const val EMPTY = '.'
    }
}