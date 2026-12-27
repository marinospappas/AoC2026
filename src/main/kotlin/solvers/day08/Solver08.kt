package org.dev.mp.solvers.day08

import kotlin.math.sqrt
import org.dev.mp.Solver

class Solver08 : Solver {

    override fun solve1(input: List<String>): String {
        val (seed, paswdStart, paswdLength) = parseInput(input)
        return (0..<paswdLength)
            .map { charAt(seed, paswdStart.toLong() + it) }
            .joinToString("")
    }

    override fun solve2(input: List<String>): String {
        val (seed, paswdStart, paswdLength) = parseInput(input)
        return (0..<paswdLength)
            .map { charAt(seed, paswdStart + 100_000_000_000_000 + it) }
            .joinToString("")
    }

    fun sourceOf(position: Long, seedLength: Int): Long {
        val q = position - seedLength
        var n = ((sqrt(8.0 * q + 1) - 1) / 2).toLong()
        while (n * (n + 1) / 2 >= q) n--     // correct any rounding from sqrt
        while (n * (n + 1) / 2 < q) n++
        val j = q - n * (n - 1) / 2
        return 2 * n - j
    }

    fun charAt(seed: String, position: Long): Char {
        var p = position
        while (p > seed.length) p = sourceOf(p, seed.length)
        return seed[(p - 1).toInt()]
    }

    fun parseInput(lines: List<String>): Triple<String, Int, Int> {
        return Triple(
            lines[0].split(": ")[1],
            lines[1].split(": ")[1].toInt(),
            lines[2].split(": ")[1].toInt(),
        )
    }
}