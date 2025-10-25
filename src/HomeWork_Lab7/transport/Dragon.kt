package HomeWork_Lab7.transport

class Dragon(name: String, speed: Int, capacity: Int) : Transport(name, speed, capacity) {

    override fun move() {
        println("Драгон $name летит высоко над землёй")
    }

    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}