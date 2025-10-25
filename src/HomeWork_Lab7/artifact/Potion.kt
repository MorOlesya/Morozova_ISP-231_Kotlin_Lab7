package HomeWork_Lab7.artifact

class Potion(name: String, power: Int, rarity: String, val timeHours: Int, val consumable : Boolean) : MagicItem(name, power, rarity) {

    fun effectDuration(){
        println("Длительность эффекста зелья $name: $timeHours сек.")
    }

    fun isConsumable(): String{
        return if (consumable == true){
            "многоразовое"
        } else {
            "одноразовое"
        }
    }

    override fun describe() {
        println("Название: $name \nСила: $power \nРедкость: $rarity")
        effectDuration()
    }

    override fun use() {
        println("Вы использовали зелье!")
        if (isConsumable() == "многоразовое"){
            println("Вы можете использовать зелье повторно")
        } else {
            println("Зелье закончилось! Приготовьте новое!")
        }
    }
}