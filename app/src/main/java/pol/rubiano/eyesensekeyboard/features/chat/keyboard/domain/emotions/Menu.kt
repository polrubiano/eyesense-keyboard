package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.emotions

import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAction
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAssignment
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Keyboard
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts.KeyboardLayout

sealed interface Menu {
    val opener: KeyAction
    val options: List<Option>

    data object Emotions : Menu {
        override val opener = KeyAction.SelectEmotion
        override val options: List<Option> = listOf(Emotion.HAPPY, Emotion.SAD, Emotion.ANGRY)
    }
}

fun KeyAction.menu(): Menu? = when (this) {
    KeyAction.SelectEmotion -> Menu.Emotions
    KeyAction.DeleteCharacter,
    KeyAction.ClearText,
    KeyAction.Speak,
    KeyAction.OpenSettings -> null
}

fun Keyboard.showing(menu: Menu): Keyboard {
    val choices = listOf(KeyAssignment.Choice(null)) + menu.options.map { KeyAssignment.Choice(it) }

    return copy(
        layout = KeyboardLayout(
            name = menu.toString(),
            keys = choices,
            corners = layout.corners.filterValues { it == menu.opener },
        ),
        withSpaceBar = false,
    )
}
