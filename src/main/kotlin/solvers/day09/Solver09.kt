package org.dev.mp.solvers.day09

import org.dev.mp.Solver
import org.dev.mp.Solver.Companion.isTest
import org.dev.mp.lib.Direction
import org.dev.mp.lib.Grid
import org.dev.mp.lib.Point

class Solver09 : Solver {

    override fun solve1(input: List<String>): Long {
        val initialPcb: Grid<PcbTrace> = Grid(input, { c -> PcbTrace.fromChar(c) })
        val finalPcb = generateSequence(initialPcb) { pcb ->
            val updatedPcb = Grid(pcb.data, pcb.size)
            (0..pcb.size.second).forEach { y -> (0..pcb.size.first).forEach { x ->
                updatedPcb[x, y].let { d ->
                    if (d == PcbTrace.UNKNOWN) {   // if pcb point is empty try to fill it
                        val connections = Direction.entries.map { dir ->   // the connections coming towards this point
                            val neighbour = updatedPcb[Point(x, y).nextTo(dir)] ?: PcbTrace.OBSTRUCTION  // off board acts as an obstruction
                            neighbour.connectsTo[dir.oppositeOrdinal()]
                        }
                        PcbTrace.validTraces().singleOrNull { it.connectsTo.matches(connections) }?.let {
                            updatedPcb[x, y] = it   // if valid connections, update pcd with trace
                        }
                    }
                }
            } }
            updatedPcb.takeIf { updatedPcb != pcb }
        }.last()
        if (isTest) finalPcb.printGrid()
        return calculateResult(finalPcb)
    }

    fun calculateResult(pcb: Grid<PcbTrace>) =
        (0..pcb.size.second).flatMap { y ->
            (0..pcb.size.first).map { x ->
                pcb[x, y]?.let { it.cost * (1L + y + 1000L * x) } ?: error("could not calculate $x, $y")
            }
        }.sum()

    override fun solve2(input: List<String>): Int {
       return 0
    }

    fun List<Boolean?>.matches(other: List<Boolean?>): Boolean {
        if (other.size != size) return false
        return indices.all {
            other[it] == null || this[it] == other[it]
        }
    }
}