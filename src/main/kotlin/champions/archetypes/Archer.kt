package org.example.champions.archetypes

import org.example.champions.Dice
import org.example.champions.items.ArmorType
import org.example.champions.items.WeaponType

class Archer(
    strength: Int,
    dexterity: Int,
    constitution: Int,
    intelligence: Int,
    wisdom: Int,
    charism: Int,
    weapons: MutableList<WeaponType>,
    armors: MutableList<ArmorType>,
    powers: MutableList<String>
) : Archetype(strength, dexterity, constitution, intelligence, wisdom, charism, weapons, armors, powers)

class ArcherFactory : ArchetypeFactory<Archer> {
    override fun createArchetype(diceType: String, heroicAttributes: List<Int>?): Archer? {
        var armors = mutableListOf(
            ArmorType.LIGHT
        )
        var weapons = mutableListOf(
            WeaponType.SHORT_SWORD,
            WeaponType.DAGGER,
            WeaponType.CROSSBOW,
            WeaponType.SLING,
            WeaponType.BOW
        )

        if (diceType == "classic") {
            val attributesValues = Dice.classicRoll()
            return Archer(
                attributesValues[0],
                attributesValues[1],
                attributesValues[2],
                attributesValues[3],
                attributesValues[4],
                attributesValues[5],
                weapons,
                armors,
                mutableListOf<String>()
            )
        } else if (diceType == "adventure") {
            val attributesValues = Dice.adventureRoll()
            return Archer(
                attributesValues[0],
                attributesValues[1],
                attributesValues[2],
                attributesValues[3],
                attributesValues[4],
                attributesValues[5],
                weapons,
                armors,
                mutableListOf<String>()
            )
        } else if (diceType == "heroic" && heroicAttributes != null) {
            return Archer(
                heroicAttributes[0],
                heroicAttributes[1],
                heroicAttributes[2],
                heroicAttributes[3],
                heroicAttributes[4],
                heroicAttributes[5],
                weapons,
                armors,
                mutableListOf<String>()
            )
        } else {
            return null
        }
    }
}