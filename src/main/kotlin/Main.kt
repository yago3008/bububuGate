package org.example

import org.example.champions.Champion
import org.example.champions.archetypes.WarriorFactory
import org.example.champions.races.Human

fun main() {
    var humanWarrior = Champion.createChampion(WarriorFactory(), Human(), "adventure")
    println(humanWarrior.toString())

    var elfMage = Champion.createChampion(WarriorFactory(), Human(), "heroic")
    println(elfMage.toString())
}
