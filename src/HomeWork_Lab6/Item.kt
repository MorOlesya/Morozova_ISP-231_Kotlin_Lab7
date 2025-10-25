package HomeWork_Lab6

class Item{
    val name: String
    val type: String
    val value: Int

    constructor(name: String, type: String, value: Int){
        this.name = ""
        this.type = ""
        this.value = 0
    }

    constructor(name: String, type: String) : this(name, type, 0)

    fun printInfo(){
        println("Название: $name")
        println("Тип: $type")
        println("Цена: $value")
    }
}