import AdventPuzzle.Part.*
import org.junit.jupiter.api.Test

private fun solve(input: String, part: AdventPuzzle.Part): Long {
    val frequencyMap = FrequencyMap(input.lines().map { it.toLong() })
    return when (part) {
        PART_1 -> frequencyMap.mostFrequent.take(3).map { it.value }.multiply()
        PART_2 -> frequencyMap.leastFrequent.take(3).map { it.value }.multiply()
    }
}

private fun part1(input: String): Long = solve(input, PART_1)
private fun part2(input: String): Long = solve(input, PART_2)

class Day202601 {
    @Test
    fun test() {
        val task = AdventPuzzle("2026", "01")

        answer(value = part1(task.testInput), toEqual = 186276)
        answer(value = part2(task.testInput), toEqual = 193050)

        answer(value = part1(task.input), toEqual = 183804900)
        answer(value = part2(task.input), toEqual = 205555632)
    }
}
