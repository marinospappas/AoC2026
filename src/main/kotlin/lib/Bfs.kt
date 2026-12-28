package org.dev.mp.lib

class Bfs<T> {

    fun distance(graph: Map<T, Set<T>>, start: T, end: T): Int? {
        val dist = mutableMapOf(start to 0)
        val queue = ArrayDeque(listOf(start))
        while (queue.isNotEmpty()) {
            val node = queue.removeFirst()
            if (node == end) return dist[node]
            for (next in graph[node].orEmpty()) {
                if (next !in dist) {
                    dist[next] = dist.getValue(node) + 1
                    queue.add(next)
                }
            }
        }
        return null    // no route between them
    }

    fun allDistancesFrom(graph: Map<T, Set<T>>, start: T): Map<T, Int> {
        val dist = mutableMapOf(start to 0)
        val queue = ArrayDeque(listOf(start))
        while (queue.isNotEmpty()) {
            val node = queue.removeFirst()
            for (next in graph[node].orEmpty()) {
                if (next !in dist) {
                    dist[next] = dist.getValue(node) + 1
                    queue.add(next)
                }
            }
        }
        return dist
    }
}