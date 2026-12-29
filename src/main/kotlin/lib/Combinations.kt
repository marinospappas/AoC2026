package org.dev.mp.lib

fun <T> List<T>.sequencesOf(n: Int): List<List<T>> =
    (1..n).fold(listOf(emptyList<T>())) { acc, _ ->
        acc.flatMap { prefix -> map { prefix + it } }
    }

fun <T> List<T>.combinations(n: Int): Sequence<List<T>> = sequence {
    if (n !in 0..size) return@sequence
    if (n == 0) {
        yield(emptyList())
        return@sequence
    }
    val indices = IntArray(n) { it }
    while (true) {
        // Yield the current combination
        yield(indices.map { this@combinations[it] })
        // Find the rightmost index that can be incremented
        var i = n - 1
        while (i >= 0 && indices[i] == i + size - n)
            i--
        // If no index can be incremented, all combinations have been generated
        if (i < 0) break
        // Increment this index and reset all subsequent indices
        indices[i]++
        for (j in i + 1 until n)
            indices[j] = indices[j - 1] + 1
    }
}

