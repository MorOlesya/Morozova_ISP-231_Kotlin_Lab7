package Pets

class Cat(name: String, val stealth: Int) : Pet(name = name, speed = 80, maxHealth = 150) {

    override fun makeSound() {
        println("$name мяукает")
    }

    override fun describe(){
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
        println("Наш $name ${if (stealth > 50) "очень скрытный ($stealth скрытности!) и тихий!" else "не скрытный ($stealth скрытности) и очень шумный!"}")
    }
}