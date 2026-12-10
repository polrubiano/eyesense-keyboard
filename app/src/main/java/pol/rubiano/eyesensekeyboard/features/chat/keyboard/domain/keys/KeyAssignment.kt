package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys

import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.emotions.Option

sealed interface KeyAssignment {

    data class Text(val value: String) : KeyAssignment {
        init {
            require(value.isNotEmpty()) { "A text key can't be empty" }
        }
    }

    data class Function(val action: KeyAction) : KeyAssignment

    data class Choice(val option: Option?) : KeyAssignment
}
