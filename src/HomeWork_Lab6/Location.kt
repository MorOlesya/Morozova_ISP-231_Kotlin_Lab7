package HomeWork_Lab6

class Location(
    val name: String = "Поле",
    val dangerLevel: String = "Лёгкий",
    val requiredLevel: Int = 0
) {
    fun isDangerous(): Boolean{
        return when {
            dangerLevel.lowercase() == "сложный" -> true
            else -> false
        }
    }
}