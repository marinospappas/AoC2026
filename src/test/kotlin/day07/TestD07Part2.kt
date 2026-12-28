package day07

import org.dev.mp.getInput
import org.dev.mp.solvers.day11.Solver11
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD07Part2 {

    val solver = Solver11()
    val inputFile = "src/test/resources/03/input.txt"

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        val result = solver.solve2(input)
        println("Part 2 result: $result")
        assertEquals(0, result)
    }

}