package HomeWork_Lab7.artifact

fun main() {
    val potion1 = Potion("Скорость 2", 2, "Rare", 68, true)
    val potion2 = Potion("Скорость 1", 2, "Common", 60, false)

    val weapon1 = Weapon("Коса", 10, "Epic", "Огонь", false)
    val weapon2 = Weapon("Меч", 10, "Common", "Огонь", true)

    val relic1 = Relic("Око правды", 100, "Epic", "Демоническое", 1)
    val relic2 = Relic("Осколок Чистой Силы", 150, "Epic", "Эльфийское", 100)

    val items = listOf<MagicItem>(
        weapon1, weapon2,
        potion1, potion2,
        relic1, relic2
    )

    for (item in items){
        item.describe()
        item.use()
        println()
    }
}