package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry

fun List<Point>.insetBy(distance: Float): List<Point> {
    if (distance <= 0f) return this
    require(isEmpty() || size >= 3) { "A polygon needs at least 3 corners to be inset, got $size" }

    return indices.map { i -> insetCorner(i, distance) }
}

private fun List<Point>.insetCorner(i: Int, distance: Float): Point {
    val vertex = this[i]
    val previous = neighbors(i, step = -1) ?: return vertex
    val next = neighbors(i, step = 1) ?: return vertex

    return if (vertex.isInLineWith(previous, next)) {
        vertex + inwardOf(previous, vertex) * distance
    } else {
        shifted(previous, vertex, distance).crossingWith(shifted(vertex, next, distance))
    }
}

private fun List<Point>.neighbors(i: Int, step: Int): Point? =
    (1 until size)
        .map { k -> this[(i + k * step).mod(size)] }
        .firstOrNull { !it.isSameAs(this[i]) }

private fun inwardOf(a: Point, b: Point): Point =
    a.directionTo(b).quarterTurnClockwise()

private fun shifted(a: Point, b: Point, distance: Float): Line =
    Line(a + inwardOf(a, b) * distance, a.directionTo(b))

fun <T> List<T>.around(i: Int): Triple<T, T, T> =
    Triple(this[(i - 1 + size) % size], this[i], this[(i + 1) % size])

fun List<Point>.clippedTo(width: Float, height: Float): List<Point> {
    var result = this
    result = result.clip({ it.x >= -SAME_POINT_DISTANCE }) { a, b -> a.atX(b, 0f) }
    result = result.clip({ it.x <= width + SAME_POINT_DISTANCE }) { a, b -> a.atX(b, width) }
    result = result.clip({ it.y >= -SAME_POINT_DISTANCE }) { a, b -> a.atY(b, 0f) }
    result = result.clip({ it.y <= height + SAME_POINT_DISTANCE }) { a, b -> a.atY(b, height) }
    return result.withoutRepeatedCorners()
}

private fun List<Point>.clip(
    inside: (Point) -> Boolean,
    crossing: (Point, Point) -> Point,
): List<Point> {
    if (isEmpty()) return this
    val out = mutableListOf<Point>()
    indices.forEach { i ->
        val (previous, current) = around(i)
        if (inside(current)) {
            if (!inside(previous)) out += crossing(previous, current)
            out += current
        } else if (inside(previous)) {
            out += crossing(previous, current)
        }
    }
    return out
}

private fun List<Point>.withoutRepeatedCorners(): List<Point> =
    filterIndexed { i, corner ->
        val (_, _, next) = around(i)
        !corner.isSameAs(next)
    }
