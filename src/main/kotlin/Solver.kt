package org.dev.mp

interface Solver {

    fun solve1(input: List<String>): Any

    fun solve2(input: List<String>): Any

    companion object {
        var isTest: Boolean = false
    }
}