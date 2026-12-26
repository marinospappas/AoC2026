package day02

import org.dev.mp.getInput
import org.dev.mp.solvers.day01.Solver01
import org.dev.mp.solvers.day02.Solver02
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.Test
import kotlin.test.assertEquals

class TestD2Part2 {

    val solver = Solver02()

    @ParameterizedTest
    @CsvSource(value = [
        "rybryb, 32", "vrvbvg, 33", "groovyyoyo, 55", "roygbvroygbvroygbv, 103"
    ])
    fun testScenarios(input: String, expected: Int) {
        val result = solver.solve2(listOf(input))
        println("Part 2 result: $result")
        assertEquals(expected, result)
    }
}