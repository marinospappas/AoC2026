package org.dev.mp.solvers.day11

data class Instruction(val command : (Long) -> Long, val validRange : LongRange, val reverseCmd : (Long) -> Long) {
    fun predecessors(res: LongRange): List<LongRange> = buildList {
        val inRange = res.shift(reverseCmd).intersect(validRange)
        if (!inRange.isEmpty()) add(inRange)                   // the instruction ran
        addAll(res.subtract(validRange))        // the instruction was skipped
    }
}
