package org.dev.mp.solvers.day03

import org.dev.mp.Solver
import org.dev.mp.lib.Grid
import kotlin.collections.mapNotNull

class Solver03 : Solver {

    lateinit var grid: Grid<Char>

    override fun solve1(input: List<String>): Int {
        grid = Grid(input, { char -> char })
        return  findPairsWithSameY(grid.getDataKeys()).mapNotNull { squareExists(grid, it) }.toSet().size
    }

    override fun solve2(input: List<String>): Int {
        grid = Grid(input, { char -> char })
        return  findAllPairs(grid.getDataKeys()).mapNotNull { squareExists(grid, it) }.toSet().size
    }
}