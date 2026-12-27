package day08

import org.dev.mp.getInput
import org.dev.mp.solvers.day08.Solver08
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD08Part2 {

    val solver = Solver08()
    val inputFile = "src/test/resources/08/input.txt"

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        val result = solver.solve2(input)
        println("Part 1 result: $result")
        assertEquals("edebcaac", result)
    }

}