package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry

import kotlin.math.abs
import kotlin.math.hypot

const val SAME_POINT_DISTANCE = 1e-3f

data class Point(val x: Float, val y: Float)

operator fun Point.plus(offset: Point): Point = Point(x + offset.x, y + offset.y)

operator fun Point.minus(offset: Point): Point = Point(x - offset.x, y - offset.y)

operator fun Point.times(factor: Float): Point = Point(x * factor, y * factor)

fun Point.scaledBy(xFactor: Float, yFactor: Float): Point = Point(x * xFactor, y * yFactor)

fun Point.towards(target: Point, fraction: Float): Point = this + (target - this) * fraction

fun Point.atX(target: Point, x: Float): Point =
    towards(target, (x - this.x) / (target.x - this.x)).copy(x = x)

fun Point.atY(target: Point, y: Float): Point =
    towards(target, (y - this.y) / (target.y - this.y)).copy(y = y)

fun Point.distanceTo(otherPoint: Point): Float = hypot(otherPoint.x - x, otherPoint.y - y)

fun Point.isSameAs(otherPoint: Point): Boolean = distanceTo(otherPoint) < SAME_POINT_DISTANCE

fun Point.directionTo(otherPoint: Point): Point {
    require(!isSameAs(otherPoint)) { "There's no direction from a point to itself" }
    return (otherPoint - this) * (1f / distanceTo(otherPoint))
}

fun Point.cross(otherPoint: Point): Float = x * otherPoint.y - y * otherPoint.x

fun Point.quarterTurnClockwise(): Point = Point(-y, x)

fun Point.isInLineWith(previousPoint: Point, nextPoint: Point): Boolean =
    abs((this - previousPoint).cross(nextPoint - this)) <
            SAME_POINT_DISTANCE * (previousPoint.distanceTo(this) +
            distanceTo(nextPoint))
