package org.dev.mp.solvers.day06

import org.dev.mp.Solver
import org.dev.mp.lib.Bfs
import org.dev.mp.lib.Point
import kotlin.math.abs

class Solver06 : Solver {

    val bfs = Bfs<Int>()
    lateinit var graph: Map<Int, Set<Int>>

    var anchorCoords = mapOf(
        1 to Point(47, 30),
        2 to Point(29, 59),
        3 to Point(56, 35)
    )
    var target = 2026

    override fun solve1(input: List<String>): Int {
        graph = parseInput(input)
        // we know it's a square graph
        // find corners and inner nodes (i.e. not in the perimeter)
        val corners = graph.filter { it.value.size == 2 }.keys.toList()
        println(": $corners")
        val innerNodes = graph.filter { it.value.size == 4 }.keys.toList()
        // find the distance of each inner point from the 4 corners
        val distancesMap = innerNodes.associateWith { node ->
            corners.map { corner -> bfs.distance(graph, node, corner) }
        }
        // the inner point that has all 4 distances equal to each other is the centre
        return distancesMap.filter { it.value.all { item -> item == it.value.first() } }.map { it.key }.first()
    }

    override fun solve2(input: List<String>): Point {
        graph = parseInput(input)
        var anchorPoints = anchorCoords
        while (true) {
            // find the distances between the target node and the current anchor nodes
            // give the shape of the graph these are also the Manhattan distances
            val distances = anchorPoints.keys.associateWith { bfs.distance(graph, target, it) ?: error("bfs failed for $target, $it") }
            // find all the points that have the Manhattan distances from the anchors as found previously
            // if the intersection is only 1 point then this is our target
            findPointFromAnchors(anchorPoints, distances).also {
                point -> if (point != null) return point
            }
            anchorPoints = addMoreAnchors(anchorPoints)
        }
    }

    fun findPointFromAnchors(anchors: Map<Int, Point>, distances: Map<Int, Int>): Point? {   // returns null if none or more than 1 points found
        val pointsLists = anchors.keys.map {
            anchors[it]?.atManhattanDistance(distances[it]) ?: error("unexpected error")
        }
        val points = pointsLists.map { it.toSet() }.reduce { a, b -> a intersect b }
        return if (points.size == 1) points.single() else null
    }

    fun Point.atManhattanDistance(d: Int?): List<Point> {
        if (d == null) return emptyList()
        return buildList {
            for (dx in -d..d) {
                val dy = d - abs(dx)
                add(Point(x + dx, y + dy))
                if (dy != 0) add(Point(x + dx, y - dy))
            }
        }
    }

    fun addMoreAnchors(anchors: Map<Int, Point>): Map<Int, Point> {
        return buildMap {
            putAll(anchors)
            (graph.keys - anchors.keys).forEach { candidate ->
                val distances = anchors.keys.associateWith { anchor -> bfs.distance(graph, candidate, anchor) ?:
                    error("bfs failed for $candidate, $anchor") }
                findPointFromAnchors(anchors, distances).also { point -> if (point != null) put(candidate, point) }
            }
        }
    }

    fun parseInput(lines: List<String>): Map<Int, Set<Int>> {
        val graph =  buildMap {
            lines.forEach { line ->
                val node = line.split("-")[0].toInt()
                val neighbours = line.split("-")[1].split(",").map { it.toInt() }.toSet()
                for (neighbour in neighbours) {
                    getOrPut(node) { mutableSetOf() } .add(neighbour)
                    getOrPut(neighbour) { mutableSetOf() } .add(node)
                }
            }
        }
        return graph
    }
}