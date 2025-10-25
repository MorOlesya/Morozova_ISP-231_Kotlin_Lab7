package HomeWork_Lab7.artifact

class Relic(name: String, power: Int, rarity: String, val origin : String, var charges: Int) : MagicItem(name, power, rarity) {

    override fun describe() {
        println("Название: $name \nСила: $power \nРедкость: $rarity \nПроисхождение: $charges")
    }

    override fun use() {
        charges -= 1
        println("Вы использовали '$name'! \nКоличество оставшихся зарядов: $charges")
    }

}