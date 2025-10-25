package magic

import world.Mission

class InstantSpell(
    name: String,
    symbol: String,
    val power: Int
) : MagicEffect(name, symbol, 0) {
}