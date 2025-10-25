package world

class Contract (
    title: String,
    val clientName: String,
    val taskDescription: String,
    reward: Int,
    var isUrgent: Boolean = false
) : Mission(title, reward) {
    fun printContractInfo(){
        println("Заказчик: $clientName")
        println("Задача: $taskDescription")
        println("Награда: $reward монет")
        println("Срочность: ${if (isUrgent) "Срочно!" else "Обычный контракт"}")
    }

//    fun getReward(): Int {
//        return reward
//    }

    fun getDifficukty(): String = "Легкий"

    override fun describe() {
        println("Контракт от $clientName: $taskDescription (${if (isUrgent) "СРОЧНО" else "обычный"}), награда: $reward")
    }

}