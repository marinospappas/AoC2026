package org.dev.mp.solvers.day07

import org.dev.mp.lib.Point

sealed interface ManEntry {
    val id: String
    fun positionOrNull(): Point? = null
    fun ids(): List<String> = listOf(id)
}

data class AtPoint(override val id: String, val atPoint: Point): ManEntry {
    // P = constant
    override fun positionOrNull() = atPoint
    override fun toString() = "$id is at $atPoint"
}

data class FromPoint(override val id: String, val dist: Point, val fromId: String): ManEntry {
    // P - p1 = constant
    override fun toString() = "$id is $dist from $fromId"
    override fun ids(): List<String> = listOf(id, fromId)
}

data class BetweenPoints(override val id: String, val id1: String, val id2: String): ManEntry {
    // 2*P - p1 - p2 = 0
    override fun toString() = "$id is between $id1 and $id2"
    override fun ids(): List<String> = listOf(id, id1, id2)
}
