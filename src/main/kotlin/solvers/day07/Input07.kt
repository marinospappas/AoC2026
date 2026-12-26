package org.dev.mp.solvers.day07;

import org.dev.mp.lib.Point

class Input07 {

    fun readInput(input: List<String>): Map<String, List<ManEntry>> =
        input.mapNotNull { mapLine(it) }.groupBy { it.id }

    fun mapLine(line: String): ManEntry? {
        val parts = line.split(" ")
        if (parts.size < 4 || parts[1] != "is") return null
        val id = parts[0]
        return when {
            parts[2] == "at" -> AtPoint(id, Point.fromString(parts[3]))
            parts[2] == "between" && parts.size >= 6 -> BetweenPoints(id, parts[3], parts[5])
            parts[3] == "from" && parts.size >= 5 -> FromPoint(id, Point.fromString(parts[2]), parts[4])
            else -> null
        }
    }
}
