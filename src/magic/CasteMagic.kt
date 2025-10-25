package magic

import magic.Spell

fun main() {
//    val fireWall = Spell("Огненная Стена", 5, 3, "\uD83D\uDD25")
//    fireWall.cast()
//
//    val Vortex = Spell("Вихрь", 6, 3, "\uD83C\uDF2A\uFE0F")
//    Vortex.cast()
//
//    val iceSheet = Spell("Ледяной щит", 4, "\u2744\uFE0F")
//    iceSheet.cast()
//
//    val spell = Spell()
//    spell.cast()
//
//    println(fireWall.area())
//    println(iceSheet.area())
//    println(spell.area())

    val fireball = Spell("0rnenный шар",3, 3,
        "\u083D\uD025")
    val heal = InstantSpell("Лечение",
        "\u083D\uDC9A", 5)

    println("Заклинание: ${fireball.name}")
    println("Символ: ${fireball.symbol}")
    println("Длится: ${fireball.duration} сек")

    println("\nМгновенное заклинание: ${heal.name}")
    println("Символ: ${heal.symbol}")
    println("Сила: ${heal.power}")
    println("Длится: ${heal.duration} сек")
}