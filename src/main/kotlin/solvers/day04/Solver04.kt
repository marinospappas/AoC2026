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

    fun findInstructionLen(line: String): Int {
        var candidateLen = 0
        while (++candidateLen <= line.length) {
            val parts = line.chunked(candidateLen)
            var matches =  true
            for (n in 0 .. parts.size - 2) {
                val subParts = parts.subList(n, parts.size)
                matches = matches && subParts.all { it.matches(subParts[0]) }
            }
            if (matches) break
        }
        return candidateLen
    }

    fun String.matches(pattern: String) =
        this.indices.all { this[it] == pattern[it] || this[it] == wildCard || pattern[it] == wildCard }
}