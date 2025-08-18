package org.example
import kotlin.random.Random

enum class DiceType(val label: String) {
    D3D6("3D6"),
    D2D10("2D10")
}


class Dice {
    companion object {
        fun roll(diceType: String): Int {
            var finalValue = 0
            val parts = diceType.lowercase().split("d")
            val rounds = parts[0].toInt()
            val sides = parts[1].toInt()
            for (round in 1..rounds) {
                val value = Random.nextInt(1, sides)
                finalValue += value
            }
            return finalValue
        }
    }
}