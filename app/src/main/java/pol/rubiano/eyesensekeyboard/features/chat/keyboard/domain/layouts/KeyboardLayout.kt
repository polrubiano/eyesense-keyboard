package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts

import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.CornerKey
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAction
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAssignment

data class KeyboardLayout(
    val name: String,
    val keys: List<KeyAssignment>,
    val corners: Map<CornerKey, KeyAction> = emptyMap(),
)
