package day04

import org.dev.mp.getInput
import org.dev.mp.solvers.day04.Solver04
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD04Part1 {

    val inputFile = "src/test/resources/04/input.txt"
    val solver = Solver04()

    @Test
    fun testScenario1() {
        val input = getInput(inputFile)
        val result = solver.solve1(input)
        for (line in input) {
            println("===========================")
            println(line)
            println(">>> ${solver.findInstructionLen(line)}")
            for (i in 1 .. line.length / 2 + 1) {
                val parts = line.chunked(i)
                println("$line ($i) ->")
                parts.forEach { println("  $it") }
            }
        }
        println("Part 1 result: $result")
        assertEquals(16, result)
    }

}