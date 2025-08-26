package org.example.champions
import kotlin.collections.mutableListOf
import kotlin.random.Random

enum class DiceType(val label: String) {
    ADVENTURE("Adventure"),
    CLASSIC("Classic"),
    HEROIC("Heroic")
}

class Dice {
    companion object {
        const val NUMBER_OF_ATTRIBUTES = 6

        fun classicRoll(): MutableList<Int> {
            var attributeValues = mutableListOf<Int>()
            for (i in 1..NUMBER_OF_ATTRIBUTES) {
                attributeValues.add(classicRollAttribute())
            }

            return attributeValues
        }

        fun classicRollAttribute(): Int {

            var finalValue = 0
            val parts = "3d6".split("d")
            val rounds = parts[0].toInt()
            val sides = parts[1].toInt()
            for (round in 1..rounds) {
                val value = Random.nextInt(1, sides)
                finalValue += value
            }
            return finalValue
        }

        fun adventureRoll(): MutableList<Int> {
            var attributeValues = mutableListOf<Int>()
            for (i in 1..NUMBER_OF_ATTRIBUTES) {
                attributeValues.add(adventureRollAttribute())
            }

            return attributeValues
        }


        fun adventureRollAttribute(): Int {
            val sortedNum = mutableListOf<Int>()
            val parts = "4d6".split("d")
            val rounds = parts[0].toInt()
            val sides = parts[1].toInt()
            for (round in 1..rounds) {
                val value = Random.nextInt(1, sides)
                sortedNum.add(value)
            }
            //println("antes do sort ${sortedNum.toString()}")
            sortedNum.sort()
            //println("depois do sort ${sortedNum.toString()}")
            sortedNum.removeFirst()
            //println("sem o menor num ${sortedNum.toString()}")
            val finalValue = sortedNum.sum()
            //println("soma do sort $finalValue")
            return finalValue
        }

        fun heroicRoll(atributtesValues: MutableList<Int>): MutableList<Int> {
            return atributtesValues
        }
    }
}

