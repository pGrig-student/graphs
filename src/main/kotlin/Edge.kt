class Edge(var u: Int, var v: Int, var cost: Int) : Comparable<Edge> {
    override operator fun compareTo(other: Edge): Int {
        return cost - other.cost
    }
}