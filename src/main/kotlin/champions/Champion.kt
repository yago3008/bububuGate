package org.example.champions

import org.example.champions.archetypes.Archetype
import org.example.champions.archetypes.ArchetypeFactory
import org.example.champions.races.Race

open class Champion(
    val archetype: Archetype,
    val race: Race,
) {
    companion object {
        fun createChampion(
            archetypeFactory: ArchetypeFactory<out Archetype>,
            race: Race,
            diceType: String,
            heroicAttributes: List<Int>? = null
        ): Champion? {
            val archetype = archetypeFactory.createArchetype(diceType, heroicAttributes) ?: return null
            return Champion(archetype, race)
        }
    }

    override fun toString(): String {
        return "Champion(" +
                "strength=${archetype.strength}, " +
                "dexterity=${archetype.dexterity}, " +
                "constitution=${archetype.constitution}, " +
                "intelligence=${archetype.intelligence}, " +
                "wisdom=${archetype.wisdom}, " +
                "charisma=${archetype.charisma}, " +
                "race=$race, " +
                "archetype=${archetype::class.simpleName}" +
                ")"
    }
}
