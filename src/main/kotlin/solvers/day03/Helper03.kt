package org.dev.mp.solvers.day03

import org.dev.mp.lib.Grid
import org.dev.mp.lib.Point
import org.dev.mp.lib.minus
import org.dev.mp.lib.plus

fun findPairsWithSameY(points: List<Point>): List<Pair<Point, Point>> {
    return points
        .groupBy { it.y }
        .values
        .filter { it.size > 1 }
        .flatMap { group ->
            group.indices.flatMap { i ->
                (i + 1 until group.size).map { j ->
                    group[i] to group[j]
                }
            }
        }
}

fun findAllPairs(points: List<Point>): Sequence<Pair<Point, Point>> = sequence {
    for (i in points.indices)
        for (j in i + 1..points.lastIndex)
            yield(points[i] to points[j])
}

fun squareExists(grid: Grid<Char>, points: Pair<Point, Point>): Set<Point>? {
    val distance = (points.first - points.second).abs()
    val corner1 = points.first + distance.flip()
    val corner2 = points.second + distance.flip()
    if (grid.hasDataKey(corner1) && grid.hasDataKey(corner2)) {
        val square = setOf(points.first, points.second, corner1, corner2)
        return if (isSquare(square)) square else null
    }
    return null
}

fun squaredDistance(a: Point, b: Point): Int {
    val dx = a.x - b.x
    val dy = a.y - b.y
    return dx * dx + dy * dy
}

fun isSquare(points: Set<Point>): Boolean {
    val squareDistances = findAllPairs(points.toList()).map { squaredDistance(it.first, it.second) }
        .toList().sorted()
    return squareDistances.size == 6
            && squareDistances[0] == squareDistances[1]
            && squareDistances[0] == squareDistances[2]
            && squareDistances[0] == squareDistances[3]
            && 2 * squareDistances[0] == squareDistances[4]
            && 2 * squareDistances[0] == squareDistances[5]
}