package org.example

import org.example.champions.ArcherFactory
import org.example.champions.MageFactory
import org.example.champions.WarriorFactory

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val wFactory = WarriorFactory()
    val aFactory = ArcherFactory()
    val mFactory = MageFactory()
    val warrior = wFactory.createChampion()
    val archer = aFactory.createChampion()
    val mage = mFactory.createChampion()

    println(warrior.toString())
    println(archer.toString())
    println(mage.toString())
}