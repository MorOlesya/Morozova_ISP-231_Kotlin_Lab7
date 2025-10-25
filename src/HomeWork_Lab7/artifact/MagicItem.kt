package HomeWork_Lab7.artifact

open class MagicItem(
    val name: String,
    val power: Int,
    val rarity: String
) {

    open fun describe(){
        println("Название: $name \nСила: $power \nРедкость: $rarity")
    }

    open fun use(){}
}