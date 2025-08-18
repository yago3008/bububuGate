package org.example.champions
import org.example.Dice


class WarriorFactory : ChampionFactory<Warrior> {
    override fun createChampion(): Warrior {
        val diceType = "3D6"
        return Warrior(
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType),
            Dice.roll(diceType)
        )
    }
}

class Warrior(
    strength: Int,
    dexterity: Int,
    constitution: Int,
    intelligence: Int,
    wisdom: Int,
    charism: Int
) : Champion(strength, dexterity, constitution, intelligence, wisdom, charism)
{
}

