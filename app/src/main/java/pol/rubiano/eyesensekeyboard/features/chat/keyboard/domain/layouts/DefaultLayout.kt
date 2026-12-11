package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts

import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.CornerKey
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAction
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAssignment

enum class DefaultLayout(displayName: String, letters: String) {
    SPANISH("Castellano", "e a o s r n i d l c t u m p b g v y q h f z j ñ x k w"),
    ENGLISH("English", "e t a o i n s h r d l c u m w f g y p b v k j x q z"),
    ;

    val layout: KeyboardLayout = generateLayout(displayName, letters)

    companion object {
        val DEFAULT = SPANISH
    }
}

private val DEFAULT_CORNERS: Map<CornerKey, KeyAction> = mapOf(
    CornerKey.TOP_LEFT to KeyAction.SelectEmotion,
    CornerKey.TOP_RIGHT to KeyAction.DeleteCharacter,
    CornerKey.BOTTOM_LEFT to KeyAction.OpenSettings,
    CornerKey.BOTTOM_RIGHT to KeyAction.Speak,
)

private fun generateLayout(name: String, letters: String): KeyboardLayout {
    val sortedLetters = letters.split(" ")
    require(sortedLetters.toSet().size == sortedLetters.size) { "There are repeated letters in $name: $letters" }
    return KeyboardLayout(
        name = name,
        keys = sortedLetters.map { KeyAssignment.Text(it) },
        corners = DEFAULT_CORNERS,
    )
}
