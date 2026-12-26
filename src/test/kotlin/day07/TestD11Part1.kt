package day07

import org.dev.mp.getInput
import org.dev.mp.lib.Point
import org.dev.mp.solvers.day07.Input07
import org.dev.mp.solvers.day07.Solver07
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD07Part1 {

    val solver = Solver07()
    val inputFile = "src/test/resources/07/input.txt"

    @Test
    fun readInstructions() {
        val instructions = Input07().readInput(getInput(inputFile))
        instructions.forEach { entry -> println(entry) }
        assertEquals(8, instructions.size)
    }

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        val result = solver.solve1(input)
        println("Part 1 result: $result")
        assertEquals(Point(10185,13797), result)
    }

}