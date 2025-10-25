package HomeWork_Lab7.transport

open class Transport (
    val name: String,
    val speed: Int,
    val capacity: Int
) {

    open fun describe(){
        println("Название: $name \nСкорость: $speed км/ч \nВместительность: $capacity чел.")
    }

    open fun move(){
        println("$name движется")
    }

    open fun specialAbility(){}
}