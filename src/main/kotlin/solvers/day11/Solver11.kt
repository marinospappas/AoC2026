package org.dev.mp.solvers.day11

import org.dev.mp.Solver
import solvers.day11.Input11

class Solver11 : Solver {

    val inputProcessor = Input11()
    lateinit var program: List<Instruction>

    override fun solve1(input: List<String>): Long {
        program = inputProcessor.readInput(input)
        var result = 2026L
        program.forEach { instruction ->
            val acc = result
            result = if (acc in instruction.validRange) instruction.command(acc) else acc
        }
        return result
    }

    override fun solve2(input: List<String>): Long {
        val resultRanges = backTrack(program, 2026L)
        return resultRanges.totalCount()
    }

    fun Instruction.predecessors(y: LongRange): List<LongRange> = buildList {
        val ran = y.mapEnds(reverseCmd).intersect(validRange)
        if (!ran.isEmpty()) add(ran)                        // the instruction ran
        addAll(y.subtract(validRange))        // the instruction was skipped
    }

    fun backTrack(instructions: List<Instruction>, result: Long): List<LongRange> =
        instructions.asReversed().fold(listOf(result..result)) { candidates, ins ->
            candidates.flatMap { ins.predecessors(it) }.merge()
        }
}