package org.dev.mp.solvers.day05

import org.dev.mp.Solver
import org.dev.mp.lib.sequencesOf
import org.dev.mp.solvers.day04.Button

class Solver05 : Solver {

    override fun solve1(input: List<String>): Int {
        val buttons = input[0].split(" ").map { Button.fromInput(it) }
        val allSequences = (1..3).flatMap { buttons.sequencesOf(it) }
        return allSequences.map { sequence -> sequence.fold(0) { acc, button -> button.press(acc) } }.distinct().sum()
    }

    override fun solve2(input: List<String>): Int {
        val buttons = input[0].split(" ").map { Button.fromInput(it) }
        var numberOfPressedButtons = 0
        var allNumbers = setOf(0)
        while (true) {
            ++numberOfPressedButtons
            val newNumbers = buttons.map { button -> allNumbers.map { acc -> button.press(acc) }.filter { it < 10000 } }.flatten().toSet()
            println("button #$numberOfPressedButtons - numbers sum ${newNumbers.sum()} PREV SIZE: ${allNumbers.size} NEW SIZE: ${newNumbers.size}")
            if (newNumbers.size == allNumbers.size) break
            allNumbers = newNumbers
        }
        return allNumbers.sum()
    }
}