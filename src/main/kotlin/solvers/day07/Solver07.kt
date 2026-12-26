package org.dev.mp.solvers.day07

import org.dev.mp.Solver
import org.dev.mp.lib.Point
import kotlin.math.abs
import kotlin.math.roundToInt

class Solver07 : Solver {

    val inputProcessor = Input07()
    lateinit var graph: Map<String, List<ManEntry>>
    val target1 = "SHOVEL"
    val target2 = "X"

    override fun solve1(input: List<String>): Point {
        graph = inputProcessor.readInput(input)
        return findCoordinates(target1) ?: error("No solution")
    }

    override fun solve2(input: List<String>): Point {
        return findCoordinates(target2) ?: error("No solution")
    }

    fun findCoordinates(id: String): Point? {
        val equations = produceEquations(id)
        gaussJordanElimination(equations)
        return getTargetValue(equations)
    }

    fun gaussJordanElimination(xyz: Array<DoubleArray>) {
        var current = 0
        for (col in (0 .. xyz[0].lastIndex - 2)) {
            val pivot = (current .. xyz.lastIndex).maxByOrNull { abs(xyz[it][col]) } ?: break
            if (isZero(xyz[pivot][col])) continue
            // swap last used row with pivot row
            xyz[current] = xyz[pivot].also { xyz[pivot] = xyz[current] }
            // scale pivot row so that pivot becomes 1 and all other elements are < 1.0
            val pivotRow = xyz[current]
            val scale = pivotRow[col]
            for (i in pivotRow.indices) { pivotRow[i] /= scale }
            // eliminate the values in the pivot column above and below the current row (keep current row intact)
            for (i in xyz.indices - current) {
                val factor = xyz[i][col]
                if (isZero(factor)) continue
                for (j in pivotRow.indices) xyz[i][j] -= factor * pivotRow[j]
            }
            current++
        }
    }

    fun getTargetValue(equations: Array<DoubleArray>): Point? {
        val targetRow = equations.firstOrNull { row ->
            (0 until row.lastIndex - 2).map { row[it] }.all { isZero(it) } &&
                    !isZero(row[row.lastIndex - 2])
        } ?: return null
        return (Point(targetRow[targetRow.lastIndex - 1].roundToInt(), targetRow.last().roundToInt()))
    }

    fun produceEquations(id: String): Array<DoubleArray> {
        val allEntries = graph.values.flatten().filter { it.id != id } + (graph[id]?.get(0) ?: error("id $id not found"))
        val allIds = allEntries.flatMap { it.ids() }.distinct()
        val columnsMap = allIds.withIndex().associate { (index, value) -> value to index }
        // equations matrix - one column for each unknown plus 2 more for the x,y of the known constant
        val equations = Array(allEntries.size) { DoubleArray(columnsMap.size + 2) { 0.0 } }
        val xCol = columnsMap.size
        val yCol = columnsMap.size + 1
        allEntries.forEachIndexed { index, entry ->
            fun addFactors(f: Map<String, Double>) {
                f.forEach { (id, d) ->
                    val col = columnsMap[id] ?: error("$id not found in index map")
                    equations[index][col] = d
                }
            }
            fun addConstant(index: Int, p: Point) {
                equations[index][xCol] = p.x.toDouble()
                equations[index][yCol] = p.y.toDouble()
            }
            when (entry) {
                is AtPoint -> { addFactors(mapOf(entry.id to 1.0)); addConstant(index, entry.atPoint) }
                is FromPoint -> { addFactors(mapOf(entry.id to 1.0, entry.fromId to -1.0)); addConstant(index, entry.dist) }
                is BetweenPoints -> addFactors(mapOf(entry.id to 2.0, entry.id1 to -1.0, entry.id2 to -1.0))
            }
        }
        return equations
    }

    fun isZero(x: Double): Boolean {
        val eps = 1e-7
        return abs(x) <= eps
    }
}