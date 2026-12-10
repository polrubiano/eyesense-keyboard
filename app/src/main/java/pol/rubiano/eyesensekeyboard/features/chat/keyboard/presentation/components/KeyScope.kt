package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components

import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Dp
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.Point
import kotlin.math.roundToInt

@Stable
class KeyScope internal constructor(
    val shape: Shape,
    val labelAreaSize: Dp,
    private val labelCenter: Point,
) {
    fun Modifier.alignToLabelCenter(): Modifier = layout { measurable, constraints ->
        val placeable = measurable.measure(constraints.copy(minWidth = 0, minHeight = 0))
        layout(placeable.width, placeable.height) {
            placeable.place(
                x = (labelCenter.x - placeable.width / 2f).roundToInt(),
                y = (labelCenter.y - placeable.height / 2f).roundToInt(),
            )
        }
    }
}
