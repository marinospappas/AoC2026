package day08

import org.dev.mp.getInput
import org.dev.mp.lib.Point
import org.dev.mp.solvers.day06.Solver06
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD06Part2 {

    val solver = Solver06()
    val inputFile = "src/test/resources/06/input.txt"

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        solver.anchorCoords = mapOf(
            1 to Point(11, 20),
            2 to Point(10, 22),
            3 to Point(14, 21)
        )
        solver.target = 18
        val result = solver.solve2(input)
        println("Part 2 result: $result")
        assertEquals((Point(13, 21)), result)
    }

}