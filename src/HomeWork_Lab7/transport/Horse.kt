package HomeWork_Lab7.transport

class Horse (name: String, speed: Int, capacity: Int) : Transport(name, speed, capacity) {

    override fun describe() {
        println("Имя: $name \nСкорость: $speed км/ч \nВместительность: $capacity чел.")
    }

    override fun move() {
        println("Лошадь $name скачет по равнинам")
    }

    override fun specialAbility() {
        println("$name может ускориться в бою")
    }
}