package org.example.champions

import org.example.Dice

class MageFactory : ChampionFactory<Mage> {
    override fun createChampion(): Mage {
        val diceType = "3D6"
        return Mage(
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType)
        )
    }
}

class Mage(
    strength: Int,
    dexterity: Int,
    constitution: Int,
    intelligence: Int,
    wisdom: Int,
    charism: Int
) : Champion(strength, dexterity, constitution, intelligence, wisdom, charism)