package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing

import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.emotions.Emotion
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.emotions.Menu
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.emotions.Option
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.emotions.menu
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.emotions.showing
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAction
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAssignment
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Keyboard

data class Writing(
    val base: Keyboard,
    val text: String = "",
    val emotion: Emotion? = null,
    val openMenu: Menu? = null,
    val spoken: List<SpokenMessage> = emptyList(),
    val settingsOpen: Boolean = false,
) {
    val keyboard: Keyboard = openMenu?.let { base.showing(it) } ?: base
}

data class SpokenMessage(val emotion: Emotion?, val text: String) {
    val payload: String get() = "[${emotion?.tag.orEmpty()}][$text]"
}

fun Writing.pressed(key: KeyAssignment?): Writing {
    val typed = copy(text = text.typed(key))
    return when (key) {
        is KeyAssignment.Function -> when {
            key.action == KeyAction.Speak ->
                if (text.isEmpty()) this else typed.copy(spoken = spoken + SpokenMessage(emotion, text))
            key.action == KeyAction.OpenSettings -> typed.copy(settingsOpen = !settingsOpen)
            else -> when (val menu = key.action.menu()) {
                null -> typed
                else -> typed.copy(openMenu = if (menu == openMenu) null else menu)
            }
        }
        is KeyAssignment.Choice -> typed.storing(key.option).copy(openMenu = null)
        is KeyAssignment.Text, null -> typed
    }
}

private fun Writing.storing(option: Option?): Writing = when (option) {
    is Emotion -> copy(emotion = option)
    null -> when (checkNotNull(openMenu) { "A choice was picked with no menu open" }) {
        Menu.Emotions -> copy(emotion = null)
    }
}

fun String.typed(key: KeyAssignment?): String = when (key) {
    is KeyAssignment.Text -> this + key.value
    is KeyAssignment.Function -> when (key.action) {
        KeyAction.ClearText -> ""
        KeyAction.DeleteCharacter -> dropLast(1)
        KeyAction.Speak -> ""
        KeyAction.SelectEmotion -> this
        KeyAction.OpenSettings -> this
    }
    is KeyAssignment.Choice, null -> this
}
