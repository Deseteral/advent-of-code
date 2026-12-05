import com.github.michaelbull.itertools.permutationsWithReplacement
import org.junit.jupiter.api.Test

private fun part1(input: String): Int {
    val buttons = parse(input.lines().first())

    return (1..3).map { buttons.permutationsWithReplacement(it) }.asSequence().flatten()
        .map { execute(it) }
        .distinct()
        .sum()
}

private fun part2(input: String): Int {
    val buttons = parse(input.lines().first())

    val visited: MutableMap<String, Boolean> =
        (0..9999).associateTo(mutableMapOf()) { idx -> idx.toString() to false }

    val queue: MutableList<String> =
        mutableListOf("0")

    while (queue.isNotEmpty()) {
        val display = queue.removeFirst()
        for (button in buttons) {
            val nextDisplay = executeSingle(button, display)

            val wasVisited = visited.getValue(nextDisplay)
            val didChange = nextDisplay != display

            if (!wasVisited && didChange) {
                visited[nextDisplay] = true
                queue.add(nextDisplay)
            }
        }
    }

    return visited.entries.filter { it.value }.sumOf { it.key.toInt() }
}

private fun executeSingle(button: Button, display: String): String {
    val nextDisplay: String = when (button) {
        is Button.Append -> if (display == "0") button.value else display + button.value
        is Button.Multiply -> (display.toInt() * button.value).toString()
        is Button.Divide -> (display.toInt() / button.value).toString()
        is Button.Replace -> display.replace(button.oldValue, button.newValue)
        Button.Octal -> display.toInt().toString(8)
        Button.Backspace -> display.dropLast(1).ifEmpty { "0" }
    }

    return if (nextDisplay.length <= 4) nextDisplay else display
}

private fun execute(buttons: List<Button>): Int {
    var display = "0"
    for (action in buttons) {
        display = executeSingle(action, display)
    }
    return display.toInt()
}

private fun parse(line: String): List<Button> {
    return line.split(" ").map { it.drop(1).dropLast(1) }.map {
        when {
            it == "oct" -> Button.Octal
            it == "bksp" -> Button.Backspace
            it.startsWith("*") -> Button.Multiply(it.drop(1).toInt())
            it.startsWith("/") -> Button.Divide(it.drop(1).toInt())
            it.contains("->") -> {
                val (previous, next) = it.split("->")
                Button.Replace(previous, next)
            }

            else -> Button.Append(it)
        }
    }
}

private sealed interface Button {
    data class Append(val value: String) : Button
    data class Multiply(val value: Int) : Button
    data class Divide(val value: Int) : Button
    data class Replace(val oldValue: String, val newValue: String) : Button
    data object Octal : Button
    data object Backspace : Button
}

class Day202605 {
    @Test
    fun test() {
        val task = AdventPuzzle("2026", "05")

        answer(value = part1(task.testInput), toEqual = 4268)
        answer(value = part1(task.input), toEqual = 16122)

        answer(value = part2(task.testInput), toEqual = 35332647)
        answer(value = part2(task.input), toEqual = 41730060)
    }
}
