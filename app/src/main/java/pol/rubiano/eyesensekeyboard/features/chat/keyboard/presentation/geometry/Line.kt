package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry

class Line(val point: Point, val direction: Point)

fun Line.crossingWith(otherLine: Line): Point {
    val turn = direction.cross(otherLine.direction)
    require(turn != 0f) { "Parallel lines never cross" }
    val t = (otherLine.point - point).cross(otherLine.direction) / turn
    return point + direction * t
}
