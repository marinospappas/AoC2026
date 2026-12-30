package org.dev.mp.solvers.day05

import org.dev.mp.Solver
import org.dev.mp.lib.sequencesOf

class Solver05 : Solver {

    override fun solve1(input: List<String>): Int {
        val buttons = input[0].split(" ").map { Button.fromInput(it) }
        val allSequences = (1..3).flatMap { buttons.sequencesOf(it) }
        return allSequences.map { sequence -> sequence.fold(0) { acc, button -> button.press(acc) } }.distinct().sum()
    }

    override fun solve2(input: List<String>): Int {
        val buttons = input[0].split(" ").map { Button.fromInput(it) }
        return generateSequence(setOf(0)) { allNumbers ->
            allNumbers.flatMap { n -> tryAllButtons(n, buttons) }.toSet().takeIf { it != allNumbers }
        }.last().sum()
    }

    private fun tryAllButtons(n: Int, buttons: List<Button>) =
        buttons.map { button -> button.press(n) }.filter { it < 10000 }.toSet()

}