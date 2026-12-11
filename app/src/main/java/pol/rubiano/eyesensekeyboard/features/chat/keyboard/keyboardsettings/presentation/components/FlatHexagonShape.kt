package pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.presentation.components

import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components.PolygonShape
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.Point
import kotlin.math.sqrt

val FlatHexagonShape = PolygonShape(
    listOf(
        Point(0.25f, 0f), Point(0.75f, 0f), Point(1f, 0.5f),
        Point(0.75f, 1f), Point(0.25f, 1f), Point(0f, 0.5f),
    ),
)

val FLAT_HEXAGON_ASPECT: Float = 2f / sqrt(3f)

const val FLAT_HEXAGON_NOTCH_DEPTH = 0.25f
