package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.Point
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.around
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.distanceTo
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.scaledBy
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.towards
import kotlin.math.min

data class PolygonShape(
    private val normalizedCorners: List<Point>,
    private val cornerRadius: Float = 0f,
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val corners = normalizedCorners.map { it.scaledBy(size.width, size.height) }
        return Outline.Generic(roundedPolygonPath(corners, cornerRadius))
    }
}

private fun roundedPolygonPath(corners: List<Point>, radius: Float): Path =
    Path().apply {
        if (radius <= 0f) {
            corners.forEachIndexed { i, p -> if (i == 0) moveTo(p.x, p.y) else lineTo(p.x, p.y) }
        } else {
            corners.indices.forEach { i ->
                val (prev, v, next) = corners.around(i)
                val toPrev = v.distanceTo(prev)
                val toNext = v.distanceTo(next)
                val cut = min(radius, min(toPrev, toNext) / 2f)
                val a = v.towards(prev, cut / toPrev)
                val b = v.towards(next, cut / toNext)
                if (i == 0) moveTo(a.x, a.y) else lineTo(a.x, a.y)
                quadraticTo(v.x, v.y, b.x, b.y)
            }
        }
        close()
    }
