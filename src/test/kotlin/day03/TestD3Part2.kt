package day03

import org.dev.mp.getInput
import org.dev.mp.solvers.day01.Solver01
import org.dev.mp.solvers.day03.Solver03
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD3Part2 {

    val solver = Solver03()

    @ParameterizedTest
    @CsvSource(value = [
        "1, 1", "2, 1", "3, 1", "4, 1",
        "5, 6", "6, 6", "7, 5", "8, 196",
    ])
    fun testScenario1(fileIndex: Int, expected: Int) {
        val inputFile = "src/test/resources/03/input2_$fileIndex.txt"
        val input = getInput(inputFile)
        val result = solver.solve2(input)
        solver.grid.printGrid()
        println("Part 2 result: $result")
        assertEquals(expected, result)
    }
}