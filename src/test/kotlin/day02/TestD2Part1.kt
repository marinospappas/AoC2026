package day02

import org.dev.mp.solvers.day02.Solver02
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.assertEquals

class TestD2Part1 {

    val solver = Solver02()

    @ParameterizedTest
    @CsvSource(value = [
        "obbvb, 16", "roygbv, 11", "vbgyor, 30", "vvvvvv, 35"
    ])
    fun testScenarios(input: String, expected: Int) {
        val result = solver.solve1(listOf(input))
        println("Part 1 result: $result")
        assertEquals(expected, result)
    }
}