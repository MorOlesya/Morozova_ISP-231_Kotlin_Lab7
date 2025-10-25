package characters

import world.Quest

fun main() {
//    val hero1 = characters.Hero(name = "Артур", hp = 100, gender = "м", role ="voin", mp = 100, level = 5, element = "fire")
//    println("Герой жив? ${hero1.isAlive()}")
//    val hero2 = characters.Hero(name = "Артур", hp = 0, gender = "м", role ="voin", mp = 100, level = 5, element = "fire")
//    println("Герой жив? ${hero2.isAlive()}")


//    val hero = characters.Hero(name = "Zic", hp = 100, gender = "м", role ="voin", mp = 100, level = 5, element = "fire")
//    val easyQueast = world.Quest("Сбор трав", 2,100,"Лёгкий")
//    val hardQuest = world.Quest("Охота на дракона", 10,1000,"Сложный")
//
//    hero.canAcceptQuest(easyQueast)
//    hero.canAcceptQuest(hardQuest)
//
//    val enemy1 = characters.Enemy(name = "Гоблин", hp = 30, element = "")
//    println(enemy1.getThreatLevel())
//
//    val enemy2 = characters.Enemy(name = "Орк", hp = 100, element = "")
//    println(enemy2.getThreatLevel())
//
//    val enemy3 = characters.Enemy(name = "Дракон", hp = 200, element = "")
//    println(enemy3.getThreatLevel())
//
//    val zombie = characters.Enemy("Зомби", -100, "")
//    println(zombie.getThreatLevel())

//    val quest1 = Quest(title = "Охота", duration = 2, reward = 300, difficulty = "Средний")
//    println(quest1.goldPerHour())
//
//    val quest2 = Quest(title = "Рыбалка", duration = 0, reward = 100, difficulty = "Лёгкий")
//    println(quest2.goldPerHour())

    val blacksmith = NPC("Кузнец Ульфрик", hasQuest = true)
    println(blacksmith.giveQuest())
    blacksmith.trade()
    val dragon = Boss("Алдуин", 500, "Огонь", phaseCount = 4, isFinalBoss = true)
    dragon.startPhase(2)
    println(dragon.dropLoot())
    dragon.takeDamage( 150)

    val enemy: GameCharacter = Enemy("Джин")
    val hero: GameCharacter = Hero("Наруто")
    val npc: GameCharacter = NPC("Торговец")
    println(enemy.name)
    (enemy as Enemy).takeDamage(20)
    enemy.takeDamage(20)
    println(enemy.name)
}