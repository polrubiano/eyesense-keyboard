package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry

data class KeyOutline(
    val corners: List<Point>,
    val labelCenter: Point,
    val labelRadius: Float,
)

fun KeyOutline.insetBy(distance: Float): KeyOutline {
    require(distance >= 0f) { "The inset can't be negative ($distance)" }
    require(distance < labelRadius) { "The inset ($distance) doesn't fit in the shape (label radius $labelRadius)" }
    if (distance == 0f) return this
    return KeyOutline(
        corners = corners.insetBy(distance),
        labelCenter = labelCenter,
        labelRadius = labelRadius - distance,
    )
}

val KeyOutline.boxTopLeft: Point
    get() = Point(corners.minOf { it.x }, corners.minOf { it.y })

val KeyOutline.boxWidth: Float
    get() = corners.maxOf { it.x } - corners.minOf { it.x }

val KeyOutline.boxHeight: Float
    get() = corners.maxOf { it.y } - corners.minOf { it.y }

val KeyOutline.normalizedCorners: List<Point>
    get() {
        val topLeft = boxTopLeft
        val width = boxWidth
        val height = boxHeight
        return corners.map { (it - topLeft).scaledBy(1f / width, 1f / height) }
    }
