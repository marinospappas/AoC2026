package org.dev.mp.solvers.day04

import org.dev.mp.Solver

class Solver04 : Solver {

    val wildCard = '?'

    override fun solve1(input: List<String>): Int {
        return input.sumOf { findInstructionLen(it) }
    }

    override fun solve2(input: List<String>): Int {
        return findInstructionLen(input.joinToString(""))
    }

    fun findInstructionLen(line: String) =
        generateSequence(1) { curLen ->
            val parts = line.chunked(curLen)
            curLen.takeIf { !parts.allMatch() }?.let { curLen + 1 }
        }.last()

    fun List<String>.allMatch() =
        this.indices.map { i -> this.drop(i) }.all { subList -> subList.all { it.matches(subList.first()) } }

    fun String.matches(pattern: String) =
        this.indices.all { this[it] == pattern[it] || this[it] == wildCard || pattern[it] == wildCard }
}