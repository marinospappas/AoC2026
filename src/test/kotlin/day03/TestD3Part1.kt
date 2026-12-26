package day03

import org.dev.mp.getInput
import org.dev.mp.lib.Grid
import org.dev.mp.lib.combinations
import org.dev.mp.solvers.day03.Solver03
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.assertEquals

class TestD3Part1 {

    val solver = Solver03()

    @ParameterizedTest
    @CsvSource(value = [
        "1, 1", "2, 1", "3, 1", "4, 1", "5, 2",
        "6, 2", "7, 2", "8, 2", "9, 5", "10, 30",
    ])
    fun testScenario1(fileIndex: Int, expected: Int) {
        val inputFile = "src/test/resources/03/input1_$fileIndex.txt"
        val input = getInput(inputFile)
        val result = solver.solve1(input)
        solver.grid.printGrid()
        println("Part 1 result: $result")
        assertEquals(expected, result)
    }

}