package org.dev.mp

import java.nio.file.Files
import java.nio.file.Paths
import kotlin.system.measureTimeMillis

fun main(args: Array<String>) {

    val day = if (args.isEmpty()) -1 else args[0].toInt()
    val inputFile = "src/main/resources/${String.format("%02d", day)}/input.txt"
    val input = getInput(inputFile)
    println("AoC 2026 Day: $day")
    measureTimeMillis {
        print("    part 1: ${Solvers.solverForDay[day - 1].solve1(input)} ")
    }.also { println("completed in $it msec") }
    measureTimeMillis {
        print("    part 2: ${Solvers.solverForDay[day - 1].solve2(input)} ")
    }.also { println("completed in $it msec") }
}

fun getInput(fileName: String): List<String> {
    return Files.readAllLines(Paths.get(fileName))
}