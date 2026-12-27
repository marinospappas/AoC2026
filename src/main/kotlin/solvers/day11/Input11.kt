package solvers.day11

import org.dev.mp.solvers.day11.Instruction

class Input11 {

    fun readInput(input: List<String>): List<Instruction> =
        input.map { Instruction(getCommands(it)[0], getValidRange(it), getCommands(it)[1]) }

    private fun getCommands(input: String): List<(Long) -> Long> {
        val regex = Regex("""(-?\w+)\s*([+-])\s*(-?\w+)\s*.*""")
        val s = input.replace("acc = ", "")
        val (left, op, right) = regex.matchEntire(s)?.destructured ?: error("No match")
        return listOf(toOperation(left, op, right, false), toOperation(left, op, right, true))
    }

    private fun toOperation(l: String, o: String, r: String, reverse: Boolean): (Long) -> Long {
        val c = (if (l == "acc") r else l).toLong()
        return when (o) {
            "+" -> if (!reverse) { acc -> acc + c } else { acc -> acc - c }  // acc + c
            "-" -> { acc -> c - acc }                                        // c - acc (also the same for reverse)
            else -> error("invalid operator $o")
        }
    }

    private fun getValidRange(input: String): LongRange {
        if (!input.contains(" if ")) return Long.MIN_VALUE..Long.MAX_VALUE
        else {
            val regex = Regex("""(-?\w+)\s*([<>])\s*(-?\w+)""")
            val s = input.replace(input.substring(0, input.indexOf("if ") + 3), "")
            val (left, op, right) = regex.matchEntire(s)?.destructured ?: error("No match")
            return toRange(left, op, right)
        }
    }

    private fun toRange(l: String, o: String, r: String): LongRange {
        if (l != "acc") error("mismatch in condition")
        return when (o) {
            ">" -> r.toLong() + 1..Long.MAX_VALUE
            "<" -> Long.MIN_VALUE..<r.toLong()
            else -> error("invalid operator $o")
        }
    }
}
