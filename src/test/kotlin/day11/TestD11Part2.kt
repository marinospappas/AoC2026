package day11

import org.dev.mp.getInput
import org.dev.mp.solvers.day11.Solver11
import solvers.day11.Input11
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD11Part2 {

    val solver = Solver11()
    val inputFile = "src/test/resources/11/input.txt"

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        solver.program = Input11().readInput(input)
        val result = solver.solve2(input)
        println("Part 2 result: $result")
        assertEquals(40, result)
    }

}