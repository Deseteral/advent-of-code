import AdventPuzzle.Part.*
import org.junit.jupiter.api.Test

private fun solve(input: String, part: AdventPuzzle.Part): Int {
    val program = input.lines().first().filter { waypoints.contains(it) }

    return when (part) {
        PART_1 -> getDistanceForPath(program)
        PART_2 -> getDistanceForPath(rearrange(program))
    }
}

private fun part1(input: String): Int = solve(input, PART_1)
private fun part2(input: String): Int = solve(input, PART_2)

private val waypoints = listOf('r', 'o', 'y', 'g', 'b', 'v')

private fun getDistance(from: Char, to: Char): Int {
    val fromIdx = waypoints.indexOf(from)
    val toIdx = waypoints.indexOf(to)

    return when {
        fromIdx == toIdx -> 6
        toIdx > fromIdx -> toIdx - fromIdx
        fromIdx > toIdx -> (toIdx + waypoints.size) - fromIdx
        else -> unreachable()
    }
}

private fun getDistanceForPath(program: String): Int {
    val path = "r$program"
    var totalDistance = 0
    for (positionIdx in 1..<path.length) {
        totalDistance += getDistance(path[positionIdx-1], path[positionIdx])
    }
    return totalDistance
}

private fun getNextBest(current: Char, left: Set<Char>): Char {
    if (left.contains(current)) {
        return current
    } else {
        var currentIdx = waypoints.indexOf(current)
        while (true) {
            val nextBestIdx = Math.floorMod(currentIdx - 1, waypoints.size)
            val nextBest = waypoints[nextBestIdx]

            if (left.contains(nextBest)) {
                return nextBest
            } else {
                currentIdx -= 1
            }
        }
    }
}

private fun rearrange(program: String): String {
    val fm: MutableMap<Char, Long> = FrequencyMap(program.map { it }).itemToCountMap.toMutableMap()
    var newPath = ""
    var current = 'r'

    while (fm.keys.isNotEmpty()) {
        val best = getNextBest(current, fm.keys)
        newPath += best
        fm[best] = fm[best]!! - 1
        if (fm[best] == 0L) fm.remove(best)
        current = best
    }

    return newPath
}

class Day2022602 {
    @Test
    fun test() {
        val task = AdventPuzzle("2026", "02")

        answer(value = part1("obbvb"), toEqual = 16)
        answer(value = part2("rybryb"), toEqual = 32)

        answer(value = part1(task.input), toEqual = 3756)
        answer(value = part2(task.input), toEqual = 6247)
    }
}
