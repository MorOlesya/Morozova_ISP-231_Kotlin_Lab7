package Pets

class Bear(name: String, val strength: Int) : Pet(name = name, speed = 50, maxHealth = 550) {

    override fun makeSound() {
        println("$name рычит")
    }

    override fun describe(){
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
        println("У $name ${if (strength > 50) "сила богатырская - $strength" else "мало сил, всего - $strength"}")
    }
}