package org.dev.mp.solvers.day06

import org.dev.mp.Solver
import org.dev.mp.lib.Bfs
import org.dev.mp.lib.Point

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
        val h = Helper06(graph)
        return generateSequence(anchorCoords) { anchors ->
            h.addMoreAnchors(anchors).takeIf { it.size > anchors.size }
        }.firstNotNullOfOrNull {  h.findPointFromAnchors(target, it) }
            ?: error("no solution")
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