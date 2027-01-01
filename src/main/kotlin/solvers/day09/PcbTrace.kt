package org.dev.mp.solvers.day09

import org.dev.mp.lib.Direction


enum class PcbTrace(
    val symbol: Char,
    val connectsTo: List<Boolean?>,  // 4 elements: to which direction this trace connects to in order starting form up and going clockwise
    val cost: Int = 0
) {
    TOP_LEFT('F', listOf(false, true, true, false), 5),
    TOP_RIGHT('7', listOf(false, false, true, true), 7),
    BOTTOM_RIGHT('J', listOf(true, false, false, true), 13),
    BOTTOM_LEFT('L', listOf(true, true, false, false), 11),
    HORIZONTAL('-', listOf(false, true, false, true), 3),
    VERTICAL('|', listOf(true, false, true, false), 2),
    OBSTRUCTION('#', listOf(false, false, false, false)),
    UNKNOWN('.', listOf(null, null, null, null));

    fun getPossibleNeighbours(i: Int) =
        validTraces().filter { trace -> trace.connectsTo[Direction.entries[i].oppositeOrdinal()] == true }.toSet()

    override fun toString() = symbol.toString()

    companion object {
        fun validTraces() = listOf(TOP_LEFT, TOP_RIGHT, BOTTOM_RIGHT, BOTTOM_LEFT, HORIZONTAL, VERTICAL)
        fun fromChar(c: Char) = entries.firstOrNull { it.symbol == c } ?: error("Unknown symbol $c")
    }
}
