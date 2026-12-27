package org.dev.mp.solvers.day11

fun LongRange.intersect(o: LongRange): LongRange =
    maxOf(first, o.first)..minOf(last, o.last)

/** The parts of this range that are not in [o] (0, 1 or 2 pieces). */
fun LongRange.subtract(o: LongRange): List<LongRange> {
    if (intersect(o).isEmpty()) return listOf(this)
    return buildList {
        if (first < o.first) add(first..o.first - 1)
        if (last > o.last) add(o.last + 1..last)
    }
}

/** Applies a shift or flip to a range by moving only its two ends. */
fun LongRange.mapEnds(f: (Long) -> Long): LongRange {
    val a = f(first)
    val b = f(last)
    return minOf(a, b)..maxOf(a, b)
}

/** Sorts the ranges and joins those that overlap or touch. */
fun List<LongRange>.merge(): List<LongRange> {
    val out = mutableListOf<LongRange>()
    for (r in sortedBy { it.first }) {
        val prev = out.lastOrNull()
        if (prev != null && (r.first <= prev.last || r.first - 1 == prev.last)) {
            out[out.lastIndex] = prev.first..maxOf(prev.last, r.last)
        } else {
            out += r
        }
    }
    return out
}

fun List<LongRange>.totalCount(): Long = sumOf { it.last - it.first + 1 }