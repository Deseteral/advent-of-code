import org.junit.jupiter.api.Test

private fun findMinInstructionSize(line: String): Int {
    for (chunkSize in 1..line.length) {
        val chunks = line.chunked(chunkSize)

        var valid = true

        for (columnIdx in 0..chunkSize) {
            val distinctCharsInThisColumn = chunks
                .mapNotNull { chunk -> chunk.getOrNull(columnIdx) }
                .filter { it != '?' }
                .distinct()
                .size

            if (distinctCharsInThisColumn > 1) {
                valid = false
                break
            }
        }

        if (valid) return chunkSize
    }
    unreachable()
}

private fun part1(input: String) =
    input.lines().sumOf { line -> findMinInstructionSize(line) }
private fun part2(input: String) =
    findMinInstructionSize(input.lines().joinToString(""))

class Day202604 {
    @Test
    fun test() {
        val task = AdventPuzzle("2026", "04")

        answer(value = part1(task.testInput), toEqual = 16)

        answer(value = part1(task.input), toEqual = 7936)
        answer(value = part2(task.input), toEqual = 1532)
    }
}
