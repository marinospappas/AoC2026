package org.dev.mp.solvers.day02

import org.dev.mp.Solver

class Solver02 : Solver {

    val pattern = "roygbv"
    lateinit var inputProg: String

    override fun solve1(input: List<String>): Any {
        inputProg = input[0]
        var current = pattern.substring(1) + pattern
        var dist = 0
        inputProg.forEach { c ->
            val index = current.indexOf(c)
            dist += (index + 1)
            current = current.substring(index + 1) + pattern
        }
        return dist
    }

    override fun solve2(input: List<String>): Any {
        val pattern = pattern.substring(1) + pattern[0]
        inputProg = input[0]
        var program = ""
        pattern.reversed().forEach { c ->
            val count = inputProg.count({ it == c})
            if (count > 0) {
                program += "$c".repeat(count)
            }
        }
        return solve1(listOf(program))
    }
}