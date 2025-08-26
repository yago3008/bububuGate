package org.example.champions.archetypes

interface ArchetypeFactory<T : Archetype> {
    fun createArchetype(diceType: String, heroicAttributes: List<Int>? = null): T?
}