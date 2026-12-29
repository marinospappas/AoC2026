package day05

import org.dev.mp.getInput
import org.dev.mp.solvers.day05.Solver05
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD05Part1 {

    val inputFile = "src/test/resources/05/input.txt"
    val solver = Solver05()

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        println(input)
        val result = solver.solve1(input)
        println("Part 1 result: $result")
        assertEquals(4268, result)
    }

}