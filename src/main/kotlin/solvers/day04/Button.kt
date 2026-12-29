package org.dev.mp.solvers.day04

sealed interface Button {

    val value: Int?

    fun press(a: Int): Int

    companion object {
        fun fromInput(input: String): Button {
            val s = input.substring(1, input.length - 1)
            if (s.length == 1 && s[0].isDigit()) return NumberButton(s.toInt())
            if (s.length == 2 && s[0] == '*') return MultiplyButton(s.substring(1).toInt())
            if (s.length == 2 && s[0] == '/') return DivideButton(s.substring(1).toInt())
            if (s.length == 4 && s.substring(1, 3) == "->") return ReplaceButton(s.substring(0, 1), s.substring(3, 4))
            if (s.length == 3 && s == "oct") return OctalButton()
            if (s.length == 4 && s == "bksp") return BackspaceButton()
            error("Invalid input: $input")
        }
    }
}

class NumberButton(override val value: Int) : Button {
    override fun press(a: Int) = 10 * a + value
    override fun toString() = "[$value]"
}

class MultiplyButton(override val value: Int) : Button {
    override fun press(a: Int) = a * value
    override fun toString() = "[*$value]"
}

class DivideButton(override val value: Int) : Button {
    override fun press(a: Int) = a / value
    override fun toString() = "[/$value]"
}

class ReplaceButton(val old: String, val new: String) : Button {
    override val value = null
    override fun press(a: Int) = a.toString().replace(old, new).toInt()
    override fun toString() = "[$old->$new]"

}

class OctalButton : Button {
    override val value = null
    override fun press(a: Int) = a.toString(8).toInt()
    override fun toString() = "[oct]"
}

class BackspaceButton : Button {
    override val value = null
    override fun press(a: Int) = a / 10
    override fun toString() = "[bksp]"
}