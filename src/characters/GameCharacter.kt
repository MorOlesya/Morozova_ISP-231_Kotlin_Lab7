package characters

import javax.swing.text.Element

open class GameCharacter (
    val name: String,
    open var hp: Int,
    val element: String = "Нейтральный"
) {
}