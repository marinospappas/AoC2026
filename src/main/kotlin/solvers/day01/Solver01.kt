package org.dev.mp.solvers.day01

import org.dev.mp.Solver

class Solver01 : Solver {

    lateinit var problemInput: List<Int>
    lateinit var frequencyMap: Map<Int, Int>
    lateinit var sortedList: List<Int>

    override fun solve1(input: List<String>): Any {
        problemInput = convertInput(input)
        frequencyMap = problemInput.groupingBy { it }.eachCount()
        sortedList = frequencyMap.toList().sortedBy { (_, count) -> count }.reversed().map { it.first }
        return sortedList[0] * sortedList[1] * sortedList[2]
    }

    override fun solve2(input: List<String>): Any {
        val lastIndex = sortedList.lastIndex
        return sortedList[lastIndex] * sortedList[lastIndex - 1] * sortedList[lastIndex - 2]
    }

    fun convertInput(input: List<String>): List<Int> {
        return input.map { it.toInt() }
    }
}