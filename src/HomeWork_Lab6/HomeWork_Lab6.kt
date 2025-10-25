package HomeWork_Lab6

import characters.Hero
import magic.Spell

fun main() {
    //Задание 1
    println("Задание 1")
    val item1 = Item("Топор", "Оружие", 100)
    item1.printInfo()
    val item2 = Item("Шлем", "Броня")
    item2.printInfo()

    //Задание 2
    println()
    println("Задание 2")
    val loc1 = Location()
    println("Уровень '${loc1.name}' сложный? ${loc1.isDangerous()}")
    val loc2 = Location("Логово дракона", "Сложный", 10)
    println("Уровень '${loc2.name}' сложный? ${loc2.isDangerous()}")

    //Задание 3
    println()
    println("Задание 3")
    val hero3 = Hero(name = "Levi", hp = 100, gender = "м", role ="voin", mp = 100, level = 5, element = "fire")
    val fireWall = Spell("Огненная Стена", 5, 3, "\uD83D\uDD25")
    val Vortex = Spell("Вихрь", 6, 6, "\uD83C\uDF2A\uFE0F")
    println("Герой может применить заклинание 'fireWall'? ${hero3.canCast(fireWall)}")
    println("Герой может применить заклинание 'Vortex'? ${hero3.canCast(Vortex)}")

    //Задание 4
    println()
    println("Задание 4")
    val enemy4 = characters.Enemy(name = "Гоблин", hp = 30, element = "Земля")
    println("Сила ${enemy4.name}: ${enemy4.calculatePower(3)}")
}