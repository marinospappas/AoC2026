package org.dev.mp.solvers.day11

data class Instruction(val command : (Long) -> Long, val condition : (Long) -> Boolean)