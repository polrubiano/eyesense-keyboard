package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Key
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyGrid
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.KeyOutline
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.KeyboardMeasures
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.Point
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.boxHeight
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.boxTopLeft
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.boxWidth
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.insetBy
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.keyAt
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.minus
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.normalizedCorners
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.outline
import kotlin.math.roundToInt

@Composable
fun KeyGridView(
    keyGrid: KeyGrid,
    modifier: Modifier = Modifier,
    gap: Dp = 4.dp,
    cornerRounding: Float = 0.15f,
    onKeyClick: (Key) -> Unit = {},
    keyContent: @Composable KeyScope.(Key) -> Unit,
) {
    val currentOnKeyClick by rememberUpdatedState(onKeyClick)

    BoxWithConstraints(modifier) {
        val density = LocalDensity.current
        val availableWidth = constraints.maxWidth.toFloat()
        val availableHeight =
            if (constraints.hasBoundedHeight) constraints.maxHeight.toFloat()
            else Float.POSITIVE_INFINITY

        val measures = remember(keyGrid, availableWidth, availableHeight) {
            KeyboardMeasures.fit(keyGrid, availableWidth, availableHeight)
        }
        val insetPx = with(density) { gap.toPx() } / 2f
        val cornerRadiusPx = measures.hexRadius * cornerRounding

        Box(
            Modifier
                .size(
                    width = with(density) { measures.width.toDp() },
                    height = with(density) { measures.height.toDp() },
                )
                .pointerInput(measures) {
                    detectTapGestures { offset ->
                        measures.keyAt(Point(offset.x, offset.y))?.let(currentOnKeyClick)
                    }
                }
        ) {
            keyGrid.slots.forEach { gridKey ->
                key(gridKey) {
                    val outline = remember(measures, gridKey, insetPx) {
                        measures.outline(gridKey).insetBy(insetPx)
                    }
                    KeyBox(outline, cornerRadiusPx) { keyContent(gridKey) }
                }
            }
        }
    }
}

@Composable
private fun KeyBox(
    outline: KeyOutline,
    cornerRadius: Float,
    content: @Composable KeyScope.() -> Unit,
) {
    val density = LocalDensity.current
    val topLeft = outline.boxTopLeft

    val scope = remember(outline, cornerRadius, density) {
        KeyScope(
            shape = PolygonShape(outline.normalizedCorners, cornerRadius),
            labelAreaSize = with(density) { (outline.labelRadius * 2f).toDp() },
            labelCenter = outline.labelCenter - topLeft,
        )
    }

    Box(
        Modifier
            .offset { IntOffset(topLeft.x.roundToInt(), topLeft.y.roundToInt()) }
            .size(
                with(density) {
                    outline.boxWidth.toDp()
                },
                with(density) {
                    outline.boxHeight.toDp()
                })
    ) {
        scope.content()
    }
}
