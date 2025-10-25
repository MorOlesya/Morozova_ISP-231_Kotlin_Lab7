package Pets

class Wolf(name: String, val packsize: Int) : Pet(name = name, speed = 100, maxHealth = 250) {

    override fun makeSound() {
        println("$name воет")
    }

    override fun describe(){
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
        println("У $name размер стаи - $packsize")
    }
}

