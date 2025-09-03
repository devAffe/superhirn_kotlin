package org.example

import org.example.GuessVariant.*

fun main() {

    val result = GuessVariant.entries.toList().shuffled().take(4)
    var ans: List<Color> = listOf()

    println(
        entries.joinToString("  ") { "${it.variant}" } + "\n" +
        entries.joinToString("  ") { it.icon }
    )
    println("Make your first guess")

    while (!isGameWon(ans)) {
        val input: String = readLine()!!
        var guess: List<GuessVariant>

        try {
            guess = input.map(Char::digitToInt).map(GuessVariant::getByCode)
            if (guess.size != result.size) {
                throw IllegalArgumentException()
            }

            ans = evalGuess(guess, result)

            println("${collectIcons(guess)} | ${collectIcons(ans)}")
        } catch (_: IllegalArgumentException) {
            println("Invalid input, try again")
        } catch (_: NoSuchElementException) {
            println("Invalid input, try again")
        }
    }
}

fun evalGuess(guess: List<GuessVariant>, result: List<GuessVariant>): List<Color> {
    val ans: MutableList<Color> = mutableListOf()
    guess.forEachIndexed { index, singleGuess ->
        when (singleGuess) {
            result[index] -> ans.add(Color.BLACK)
            in result -> ans.add(Color.WHITE)
            else -> Unit
        }
    }
    return ans.sortedBy { color -> if (color == Color.BLACK) 0 else 1 }
}

fun isGameWon(ans: List<Color>): Boolean {
    return ans.size == 4 && ans.last() == Color.BLACK
}

inline fun <reified T> collectIcons(value: List<T>): String {
    return when (T::class) {
        GuessVariant::class -> value.joinToString(" ") { (it as GuessVariant).icon }
        Color::class -> value.joinToString(" ") { (it as Color).getIcon() }
        else -> throw IllegalArgumentException("Unsupported type")
    }
}

enum class GuessVariant(val variant: Int, val icon: String) {
    EINS(1, Color.RED.getIcon()),
    ZWEI(2, Color.GREEN.getIcon()),
    DREI(3, Color.YELLOW.getIcon()),
    VIER(4, Color.BLUE.getIcon()),
    FUENF(5, Color.MAGENTA.getIcon()),
    SECHS(6, Color.CYAN.getIcon());

    companion object {
        fun getByCode(variant: Int): GuessVariant {
            return entries.first { it.variant == variant }
        }
    }
}

enum class Color(val color: String) {
    RESET("\u001B[0m"),
    RED("\u001B[31m"),
    GREEN("\u001B[32m"),
    YELLOW("\u001B[33m"),
    BLUE("\u001B[34m"),
    MAGENTA("\u001B[35m"),
    CYAN("\u001B[36m"),
    BLACK("\u001B[30m"),
    WHITE("\u001B[37m");

    fun getIcon(): String {
        return "${this.color}●${RESET.color}"
    }
}