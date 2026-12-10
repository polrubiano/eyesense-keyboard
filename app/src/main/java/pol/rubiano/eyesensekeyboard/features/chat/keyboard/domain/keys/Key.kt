package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys

sealed interface Key {
    data class Single(val position: KeyPosition) : Key

    data class Wide(val positions: Set<KeyPosition>) : Key

    data class Corner(val corner: CornerKey) : Key
}

enum class CornerKey(val isTop: Boolean, val isLeft: Boolean) {
    TOP_LEFT(isTop = true, isLeft = true),
    BOTTOM_LEFT(isTop = false, isLeft = true),
    TOP_RIGHT(isTop = true, isLeft = false),
    BOTTOM_RIGHT(isTop = false, isLeft = false),
}
