package org.dev.mp.solvers.day11

data class Instruction(val command : (Long) -> Long, val validRange : LongRange, val reverseCmd : (Long) -> Long)
