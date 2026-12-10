package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import pol.rubiano.eyesensekeyboard.R
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAction
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAssignment
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components.KeyFace.Content.Glyph
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components.KeyFace.Content.Icon
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components.KeyFace.Style.ACTION
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components.KeyFace.Style.CHARACTER

private const val NONE_PICTOGRAM = "🚫"

data class KeyFace(val content: Content, val style: Style) {

    sealed interface Content {
        data class Glyph(val text: String) : Content

        data class Icon(@DrawableRes val drawable: Int, @StringRes val description: Int) : Content
    }

    enum class Style {
        CHARACTER,

        ACTION,
    }
}

fun KeyAssignment.face(): KeyFace = when (this) {
    is KeyAssignment.Text ->
        if (value == " ") {
            KeyFace(Icon(R.drawable.ic_space_bar, R.string.key_space), ACTION)
        } else {
            KeyFace(Glyph(value.uppercase()), CHARACTER)
        }
    is KeyAssignment.Function -> KeyFace(Icon(action.icon(), action.description()), ACTION)
    is KeyAssignment.Choice -> KeyFace(Glyph(option?.pictogram ?: NONE_PICTOGRAM), ACTION)
}

@DrawableRes
fun KeyAction.icon(): Int = when (this) {
    KeyAction.DeleteCharacter -> R.drawable.ic_backspace
    KeyAction.ClearText -> R.drawable.ic_clear_all
    KeyAction.Speak -> R.drawable.ic_speak_text
    KeyAction.SelectEmotion -> R.drawable.ic_mood
    KeyAction.OpenSettings -> R.drawable.ic_settings
}

@StringRes
fun KeyAction.description(): Int = when (this) {
    KeyAction.DeleteCharacter -> R.string.key_delete_character
    KeyAction.ClearText -> R.string.key_clear_text
    KeyAction.Speak -> R.string.key_speak
    KeyAction.SelectEmotion -> R.string.key_select_emotion
    KeyAction.OpenSettings -> R.string.key_settings
}
