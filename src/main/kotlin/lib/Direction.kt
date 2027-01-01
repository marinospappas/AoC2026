package org.dev.mp.lib

enum class Direction {
    UP,
    RIGHT,
    DOWN,
    LEFT;

    fun opposite() =
        when (this) {
            UP -> DOWN
            DOWN -> UP
            LEFT -> RIGHT
            RIGHT -> LEFT
        }

    fun oppositeOrdinal() = opposite().ordinal
}