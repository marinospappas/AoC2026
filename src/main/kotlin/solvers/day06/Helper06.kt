package org.dev.mp.solvers.day06

import org.dev.mp.lib.Bfs
import org.dev.mp.lib.Point
import kotlin.math.abs

class Helper06(val graph: Map<Int, Set<Int>>) {

    val bfs = Bfs<Int>()
    val distances = mutableMapOf<Int, Map<Int, Int>>()

    fun getDistance(id1: Int, id2: Int) =
        distances.getOrPut(id1) { bfs.allDistancesFrom(graph, id1) }.getValue(id2)

    fun findPointFromAnchors(node: Int, anchors: Map<Int, Point>): Point? {
        val (first, start) = anchors.entries.first()
        var candidates = start.atManhattanDistance(getDistance(first, node))
        for ((anchor, point) in anchors) {
            if (candidates.size <= 1) break
            val d = getDistance(anchor, node)
            candidates = candidates.filter { it.manhattanDistance(point) == d }
        }
        return candidates.singleOrNull()
    }

    fun Point.atManhattanDistance(d: Int): List<Point> {
        return buildList {
            for (dx in -d..d) {
                val dy = d - abs(dx)
                add(Point(x + dx, y + dy))
                if (dy != 0) add(Point(x + dx, y - dy))
            }
        }
    }

    fun addMoreAnchors(anchors: Map<Int, Point>): Map<Int, Point> =
        buildMap {
            putAll(anchors)
            (graph.keys - anchors.keys).forEach { candidate ->
                findPointFromAnchors(candidate, anchors).also { point -> if (point != null) put(candidate, point) }
            }
        }
}