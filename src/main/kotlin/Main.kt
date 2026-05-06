package ua.edu.nuos.tkachenko

import Edge
import Sets
import find
import union

fun main() {
    val numVertices = 6

    val edges = listOf(
        Edge(3, 6, 2),
        Edge(4, 5, 6),
        Edge(1, 2, 7),
        Edge(1, 3, 9),
        Edge(5, 6, 9),
        Edge(2, 3, 10),
        Edge(3, 4, 11),
        Edge(1, 6, 14),
        Edge(2, 4, 15)
    )


    val sortedEdges = edges.sorted()

    println("Відсортовані ребра для перевірки:")
    for (edge in sortedEdges) {
        println("Ребро (${edge.u}, ${edge.v}) з вагою ${edge.cost}")
    }

    val sets: Array<Sets?> = Array(numVertices + 1) { i -> Sets(i, 0) }

    println("\n--- Початок алгоритму Крускала ---")

    var minimumSpanningTreeCost = 0
    var edgesInMST = 0
    // Task 2
    var bottleneck = 0

    for (edge in sortedEdges) {
        val u = edge.u
        val v = edge.v

        val rootU = find(sets, u)
        val rootV = find(sets, v)

        if (rootU != rootV) {
            minimumSpanningTreeCost += edge.cost
            edgesInMST++
            union(sets, rootU, rootV)

            bottleneck = edge.cost

            println("Додано ребро ($u, $v) з вагою ${edge.cost}")
        }

        if (edgesInMST == numVertices - 1) {
            break
        }
    }

    if (edgesInMST < numVertices - 1) {
        println("NO")
    } else {
        println("Сума ваг MST: $minimumSpanningTreeCost")
        println("Bottleneck (максимальне ребро): $bottleneck")
    }
}