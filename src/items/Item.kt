package items

class Item(
    val name: String,
    val price: Int
) {

    fun displayInfo() {
        println("Toвap: $name, Цена: $price")
    }
}