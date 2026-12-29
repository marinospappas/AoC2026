package day04

import org.dev.mp.solvers.day04.Solver04
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD04Part2 {

    val solver = Solver04()

    val input = listOf(
        "rro??",
        "?g",
        "?g???",
        "??r?????",
        "??g?",
        "??",
        "yy?v?o",
        "???v",
        "b?g??",
        "?y??v?or",
        "????r?o",
        "??",
        "?????",
        "?r??v?r"
    )

    @Test
    fun testScenario1() {
        val result = solver.solve2(input)
        val line = input.joinToString("")
        println("===========================")
        println(line)
        println(solver.findInstructionLen(line))
        for (i in 1..line.length - 2) {
            val parts = line.chunked(i)
            println("$line ($i) ->")
            parts.forEach { println("  $it") }
        }
        println("Part 2 result: $result")
        assertEquals(16, result)
    }

}