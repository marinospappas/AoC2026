package day06

import org.dev.mp.getInput
import org.dev.mp.solvers.day06.Solver06
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD06Part1 {

    val solver = Solver06()
    val inputFile = "src/test/resources/06/input.txt"

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        val result = solver.solve1(input)
        println("Part 1 result: $result")
        assertEquals(19, result)
    }

}