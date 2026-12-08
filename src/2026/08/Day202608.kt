import AdventPuzzle.Part.PART_1
import AdventPuzzle.Part.PART_2
import org.junit.jupiter.api.Test

private fun generatePassword(params: GenerationParameters): String {
    fun nextStep(previous: String, step: Int): String {
        val startIdx = step - 1
        val range = startIdx..<(startIdx + step)
        val toAdd = previous.substring(range).reversed()
        return previous + toAdd
    }

    val startPosition = params.startPosition.toInt()
    val minLength = startPosition + params.length + 1

    var password = params.seed
    var step = 0
    while (password.length < minLength) {
        step += 1
        password = nextStep(password, step)
    }

    return password.substring((startPosition - 1)..<(startPosition - 1 + params.length))
}

private fun generatePasswordFast(params: GenerationParameters): String {
    fun charAtIndex(seed: String, idx: Long): Char {
        var reducedIdx = idx
        while (reducedIdx >= seed.length) {
            val offset = reducedIdx - seed.length
            val triangularRoot = computeTriangularNumberRoot(offset)
            val step = triangularRoot + 1
            val size = computeTriangularNumber(triangularRoot)
            reducedIdx = (2 * (step - 1)) - (offset - size)
        }
        return seed[reducedIdx.toInt()]
    }

    return buildString {
        val startIdx = params.startPosition - 1
        for (idx in startIdx..<(startIdx + params.length)) {
            append(charAtIndex(params.seed, idx))
        }
    }
}

private data class GenerationParameters(val seed: String, val startPosition: Long, val length: Int) {
    fun withStartPositionOffset(offset: Long) = copy(startPosition = startPosition + offset)

    companion object {
        fun fromInput(input: String): GenerationParameters {
            val (seed, s, l) = input.lines().map { it.split(": ").last() }
            return GenerationParameters(seed, s.toLong(), l.toInt())
        }
    }
}

private fun solve(input: String, part: AdventPuzzle.Part): String {
    val params = when (part) {
        PART_1 -> GenerationParameters.fromInput(input)
        PART_2 -> GenerationParameters.fromInput(input).withStartPositionOffset(100000000000000)
    }

    // Part 1 can be done with fast variant as well, but slow variant is fun - so why not.
    return when (part) {
        PART_1 -> generatePassword(params)
        PART_2 -> generatePasswordFast(params)
    }
}

private fun part1(input: String) = solve(input, PART_1)
private fun part2(input: String) = solve(input, PART_2)


class Day202608 {
    @Test
    fun test() {
        val task = AdventPuzzle("2026", "08")

        answer(value = part1(task.testInput), toEqual = "dceacbed")
        answer(value = part1(task.input), toEqual = "nhkbmvwmdwkbmdnh")

        answer(value = part2(task.testInput), toEqual = "edebcaac")
        answer(value = part2(task.input), toEqual = "bdmvwnhkkwdnhkbm")
    }
}
