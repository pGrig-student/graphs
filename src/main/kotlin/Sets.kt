import java.util.Arrays

class Sets internal constructor(var parent: Int, var rank: Int)

fun find(sets: Array<Sets?>, idx: Int): Int {
    var index = idx
    var p = sets[index]!!.parent
    while (p != index) {
        index = p
        p = sets[index]!!.parent
    }
    return index
}

fun union(sets: Array<Sets?>, x: Int, y: Int) {
    if (sets[x]!!.rank < sets[y]!!.rank) sets[x]!!.parent = y
    else if (sets[y]!!.rank < sets[x]!!.rank) sets[y]!!.parent = x
    else {
        sets[x]!!.parent = y
        sets[y]!!.rank++
    }
}
