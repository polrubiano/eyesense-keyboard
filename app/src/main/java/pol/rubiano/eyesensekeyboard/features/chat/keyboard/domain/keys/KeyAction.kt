package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys

sealed interface KeyAction {
    data object ClearText : KeyAction
    data object DeleteCharacter : KeyAction
    data object Speak : KeyAction
    data object SelectEmotion : KeyAction
    data object OpenSettings : KeyAction
}
