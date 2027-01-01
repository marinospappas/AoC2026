package org.dev.mp

import org.dev.mp.solvers.day01.Solver01
import org.dev.mp.solvers.day02.Solver02
import org.dev.mp.solvers.day03.Solver03
import org.dev.mp.solvers.day04.Solver04
import org.dev.mp.solvers.day05.Solver05
import org.dev.mp.solvers.day06.Solver06
import org.dev.mp.solvers.day07.Solver07
import org.dev.mp.solvers.day08.Solver08
import org.dev.mp.solvers.day09.Solver09
import org.dev.mp.solvers.day11.Solver11

class Solvers {

    companion object {
        var solverForDay: List<Solver> = listOf(
            Solver01(), Solver02(), Solver03(), Solver04(), Solver05(), Solver06(),
            Solver07(), Solver08(), Solver09(), Solver02(), Solver11(), Solver02(),
        )
    }
}