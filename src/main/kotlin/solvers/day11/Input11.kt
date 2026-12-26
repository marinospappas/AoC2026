package solvers.day11;

import org.dev.mp.solvers.day11.Instruction

class Input11 {

    fun readInput(input: List<String>): List<Instruction> =
        input.map { Instruction(getCommand(it), getCondition(it)) }

    fun getCommand(input: String): (Long) -> Long {
        val regex = Regex("""(-?\w+)\s*([+-])\s*(-?\w+)\s*.*""")
        val s = input.replace("acc = ", "")
        val (left, op, right) = regex.matchEntire(s)?.destructured ?: error("No match")
        return toOperation(left, op, right)
    }

    fun toOperation(l: String, o: String, r: String): (Long) -> Long {
        val left = operand(l)
        val right = operand(r)
        return when (o) {
            "+" -> { a -> left(a) + right(a) }
            "-" -> { a -> left(a) - right(a) }
            else -> error("unreachable")
        }
    }

    fun getCondition(input: String): (Long) -> Boolean {
        if (!input.contains(" if ")) return { true }
        else {
            val regex = Regex("""(-?\w+)\s*([<>])\s*(-?\w+)""")
            val s = input.replace(input.substring(0, input.indexOf("if ") + 3), "")
            val (left, op, right) = regex.matchEntire(s)?.destructured ?: error("No match")
            return toCondition(left, op, right)
        }
    }

    fun toCondition(l: String, o: String, r: String): (Long) -> Boolean {
        val left = operand(l)
        val right = operand(r)
        return when (o) {
            ">" -> { a -> left(a) > right(a) }
            "<" -> { a -> left(a) < right(a) }
            else -> error("unreachable")
        }
    }

    fun operand(s: String): (Long) -> Long =
        if (s == "acc") { a -> a }
        else s.toLong().let { n -> { _ -> n } }
}
