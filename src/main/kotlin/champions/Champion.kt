package org.example.champions

import org.example.Dice

interface ChampionFactory<T : Champion> {
    fun createChampion(): T
}

open class Champion (
    val strength: Int,
    val dexterity: Int,
    val constitution: Int,
    val intelligence: Int,
    val wisdom: Int,
    val charism: Int
) {
    override fun toString(): String {
        return "(" +
                "strength=$strength, " +
                "dexterity=$dexterity, " +
                "constitution=$constitution, " +
                "intelligence=$intelligence, " +
                "wisdom=$wisdom, " +
                "charism=$charism" +
                ")"
    }
}