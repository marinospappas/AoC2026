package day11

import org.dev.mp.getInput
import org.dev.mp.solvers.day11.Solver11
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD11Part1 {

    val solver = Solver11()
    val inputFile = "src/test/resources/11/input.txt"

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        val result = solver.solve1(input)
        println("Part 1 result: $result")
        assertEquals(3545, result)
    }

}