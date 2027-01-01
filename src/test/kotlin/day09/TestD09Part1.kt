package day09

import org.dev.mp.Solver.Companion.isTest
import org.dev.mp.getInput
import org.dev.mp.lib.Grid
import org.dev.mp.solvers.day09.PcbTrace
import org.dev.mp.solvers.day09.Solver09
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.asserter

class TestD09Part1 {

    val solver = Solver09()
    val inputFile = "src/test/resources/09/input_1.txt"

    @Test
    fun testReadInput() {
        val input = getInput(inputFile)
        val pcb: Grid<PcbTrace> = Grid(input, { c -> PcbTrace.fromChar(c) })
        pcb.printGrid()
        assertEquals(36, pcb.data.size)
        assertEquals(Pair(5, 5), pcb.size)
    }

    @ParameterizedTest
    @MethodSource("getPossibleNeighbours")
    fun testPossibleNeighbours(trace: PcbTrace, i: Int, expected: Set<PcbTrace>) {
        val result = trace.getPossibleNeighbours(i)
        println("$trace connects $i to $result")
        assertEquals(expected, result)
    }

    @Test
    fun testScenario1() {
        isTest = true
        val input = getInput("src/test/resources/09/input_1.txt")
        val result = solver.solve1(input)
        println("Part 1 result: $result")
        assertEquals(290521, result)
    }

    @Test
    fun testScenario2() {
        isTest = true
        val input = getInput("src/test/resources/09/input_2.txt")
        val result = solver.solve1(input)
        println("Part 1 result: $result")
        assertEquals(1853455, result)
    }

    companion object {
        @JvmStatic
        fun getPossibleNeighbours(): Stream<Arguments> {
            return Stream.of(
                Arguments.of(PcbTrace.TOP_LEFT, 1, setOf(PcbTrace.HORIZONTAL, PcbTrace.TOP_RIGHT, PcbTrace.BOTTOM_RIGHT)),
                Arguments.of(PcbTrace.TOP_LEFT, 2, setOf(PcbTrace.VERTICAL, PcbTrace.BOTTOM_LEFT, PcbTrace.BOTTOM_RIGHT)),
                Arguments.of(PcbTrace.TOP_RIGHT, 3, setOf(PcbTrace.HORIZONTAL, PcbTrace.TOP_LEFT, PcbTrace.BOTTOM_LEFT)),
                Arguments.of(PcbTrace.TOP_RIGHT, 2, setOf(PcbTrace.VERTICAL, PcbTrace.BOTTOM_RIGHT, PcbTrace.BOTTOM_LEFT)),

            )
        }
    }

}