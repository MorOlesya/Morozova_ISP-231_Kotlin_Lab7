package world

class Quest (
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String
) : Mission(title, reward) {

//    fun init(title: String, duration: Int, reward: Int, difficulty: String){
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficulty = difficulty
//    }
//    constructor (title: String, duration: Int, reward: Int, difficulty: String){
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficulty = difficulty
//    }

    fun printInfo() {
        println("Название квеста: ${this.title} \nBpeмя выполнения: ${this.duration} \nНаграда: ${this.reward} золотых \nУровень сложности: ${this.difficulty}")
    }

    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }

    fun goldPerHour(): Int {
        require(duration >= 0 && reward >= 0) { "Длительность и награда не могут быть отрицательным!" }
        if (duration == 0) return 0
        return reward / duration
    }

    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
    }

    fun goldPerHouse(): Int {
        require(duration >= 0) { "Длительность не может быть отрицательной!" }
        return if (duration == 0) 0 else reward / duration
    }
}