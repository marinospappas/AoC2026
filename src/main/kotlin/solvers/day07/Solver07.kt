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
            // eliminate the values in the pivot column above and below the current row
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
                is AtPoint -> {
                    addFactors(mapOf(entry.id to 1.0))
                    addConstant(index, entry.atPoint)
                }
                is FromPoint -> {
                    addFactors(mapOf(entry.id to 1.0, entry.fromId to -1.0))
                    addConstant(index, entry.dist)
                }
                is BetweenPoints -> addFactors(mapOf(entry.id to 2.0, entry.id1 to -1.0, entry.id2 to -1.0))
            }
        }
        return equations
    }

    fun isZero(x: Double): Boolean {
        val eps = 1e-7
        return abs(x) <= eps
    }












    fun findCoordinates_(id: String): Point? {
        val entries = graph.values.flatten()

        // One column per id, including ids that only appear on the right-hand side
        val columnIndices = entries.flatMap { e ->
            when (e) {
                is AtPoint -> listOf(e.id)
                is FromPoint -> listOf(e.id, e.fromId)
                is BetweenPoints -> listOf(e.id, e.id1, e.id2)
            }
        }.distinct().withIndex().associate { (i, name) -> name to i }

        val numberOfUnknowns = columnIndices.size
        val target = columnIndices[id] ?: return null

        // One equation per entry; the last two columns hold the x and y constants
        val rows = entries.map { e ->
            DoubleArray(numberOfUnknowns + 2).also { row ->
                fun add(name: String, k: Double) { row[columnIndices.getValue(name)] += k }
                fun constant(p: Point) { row[numberOfUnknowns] = p.x.toDouble(); row[numberOfUnknowns + 1] = p.y.toDouble() }
                when (e) {
                    is AtPoint -> { add(e.id, 1.0); constant(e.atPoint) }                       // P = at
                    is FromPoint -> { add(e.id, 1.0); add(e.fromId, -1.0); constant(e.dist) }   // P - A = dist
                    is BetweenPoints -> { add(e.id, 2.0); add(e.id1, -1.0); add(e.id2, -1.0) }  // 2P - A - B = 0
                }
            }
        }.toMutableList()

        // Gauss-Jordan elimination, leaving the target column until last
        val eps = 1e-7
        var used = 0
        for (col in (0 until numberOfUnknowns).filter { it != target } + target) {
            val pivot = (used until rows.size).maxByOrNull { abs(rows[it][col]) } ?: break
            if (abs(rows[pivot][col]) < eps) continue
            rows[used] = rows[pivot].also { rows[pivot] = rows[used] }

            val pivotRow = rows[used]
            val scale = pivotRow[col]
            for (c in pivotRow.indices) pivotRow[c] /= scale

            for (r in rows.indices) {
                val k = rows[r][col]
                if (r == used || k == 0.0) continue
                for (c in pivotRow.indices) rows[r][c] -= k * pivotRow[c]
            }
            used++
        }

        // The target is known only if some equation contains it and no other id
        val row = rows.firstOrNull { r ->
            abs(r[target]) > eps && (0 until numberOfUnknowns).all { it == target || abs(r[it]) < eps }
        } ?: return null
        return Point((row[numberOfUnknowns] / row[target]).roundToInt(), (row[numberOfUnknowns + 1] / row[target]).roundToInt())
    }
}