package HomeWork_Lab7.transport

fun main() {
    //Задание 1
    println("Задание 1")
    val transports = listOf<Transport>(
        Horse("Верт", 12, 2),
        Dragon("Ри", 100, 5),
        Boat("Лодка", 5, 10),
        Teleport("#1", 150, 1)
    )

    for (transport in transports){
        transport.describe()
        transport.move()
        transport.specialAbility()
        println()
    }
}