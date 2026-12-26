package day01

import org.dev.mp.getInput
import org.dev.mp.solvers.day01.Solver01
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD1Part2 {

    val inputFile = "src/test/resources/01/input.txt"
    val solver = Solver01()

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        solver.solve1(input)
        val result = solver.solve2(input)
        println("Part 1 result: $result")
        assertEquals(193050, result)
    }
}