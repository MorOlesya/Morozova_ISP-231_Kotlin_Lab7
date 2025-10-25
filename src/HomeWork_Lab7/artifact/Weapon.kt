package HomeWork_Lab7.artifact

class Weapon(name: String, power: Int, rarity: String, val type: String, val twoHanded: Boolean) : MagicItem(name, power, rarity) {

    fun damageType(){
        println("Тип урона: $type")
    }

    fun isTwoHanded(): String {
        return if (twoHanded == true) {
            "Двурукое оружие"
        } else {
            "Оружие не двурукое"
        }
    }

    override fun describe() {
        println("Название: $name \nСила: $power \nРедкость: $rarity \nТип урона: $type")
    }

    override fun use() {
        println("Наносит $type урон силой $power")
    }
}