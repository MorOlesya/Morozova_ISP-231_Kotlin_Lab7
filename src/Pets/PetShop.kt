package Pets

fun main() {
//    val wolf = Wolf()
//    println(wolf.packsize)

    val pets = listOf<Pet>(
        Wolf("Фенрих", 5),
        Cat("Кексик", 90),
        Eagle("Скайвинд"),
        Bear("Балу", 350)
    )

    for (pet in pets){
        pet.describe()
        pet.makeSound()
        println()
    }


}
