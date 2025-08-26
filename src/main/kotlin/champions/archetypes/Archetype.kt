package org.example.champions.archetypes

import org.example.champions.items.ArmorType
import org.example.champions.items.WeaponType

open class Archetype(
    val strength: Int,
    val dexterity: Int,
    val constitution: Int,
    val intelligence: Int,
    val wisdom: Int,
    val charisma: Int,
    val weapons: MutableList<WeaponType>,
    val armors: MutableList<ArmorType>,
    val powers: MutableList<String>
)
