package org.example.champions.archetypes

import org.example.champions.Dice
import org.example.champions.items.ArmorType
import org.example.champions.items.WeaponType

class Warrior(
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

class WarriorFactory : ArchetypeFactory<Warrior> {
    override fun createArchetype(diceType: String, heroicAttributes: List<Int>?): Warrior? {
        var armors = mutableListOf(
            ArmorType.LIGHT,
            ArmorType.MEDIUM,
            ArmorType.HEAVY,
            ArmorType.SHIELD
        )

        var weapons = mutableListOf(
            WeaponType.SWORD,
            WeaponType.SHORT_SWORD,
            WeaponType.DAGGER,
            WeaponType.STAFF,
            WeaponType.CROSSBOW,
            WeaponType.SLING,
            WeaponType.BOW,
            WeaponType.CLUB,
            WeaponType.MACE,
            WeaponType.HAMMER
        )

        if (diceType == "classic") {
            val attributesValues = Dice.classicRoll()
            return Warrior(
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
            return Warrior(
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
        } else if(diceType == "heroic" && heroicAttributes != null) {
            return Warrior(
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
        }
        else{
            return null
        }
    }

}