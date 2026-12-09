import AdventPuzzle.Part.*
import org.junit.jupiter.api.Test

private fun solve(input: String, part: AdventPuzzle.Part): Long {
    return when (part) {
        PART_1 -> 1
        PART_2 -> TODO()
    }
}

private fun part1(input: String): Long {
    return solve(input, PART_1)
}
private fun part2(input: String): Long {
    return solve(input, PART_2)
}

class Day20yydd {
    @Test
    fun test() {
        val task = AdventPuzzle("2026", "01")

        answer(value = part1(task.testInput), toEqual = 1)
        answer(value = part1(task.input), toEqual = 1)

//        answer(value = part2(task.testInput), toEqual = 2)
//        answer(value = part2(task.input), toEqual = 2)
    }
}
