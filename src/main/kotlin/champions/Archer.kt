package org.example.champions

import org.example.Dice

class ArcherFactory : ChampionFactory<Archer> {
    override fun createChampion(): Archer {
        val diceType = "3D6"
        return Archer(
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType)
        )
    }
}

class Archer(
    strength: Int,
    dexterity: Int,
    constitution: Int,
    intelligence: Int,
    wisdom: Int,
    charism: Int
) : Champion(strength, dexterity, constitution, intelligence, wisdom, charism)