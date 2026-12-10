package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys

import kotlin.math.abs
import kotlin.math.max

/**
 * Position of a cell in a hexagonal grid, using **axial coordinates** (q, r).
 *
 * Orientation: pointy-top hexagons (vertex up), with rows laid out horizontally.
 * Screen convention: `r` grows downward, like the Y axis in Compose.
 *
 * ```
 * r=-2           (-1,-2) (0,-2) (1,-2) (2,-2) (3,-2)
 * r=-1       (-2,-1) (-1,-1) (0,-1) (1,-1) (2,-1) (3,-1)
 * r= 0   (-3,0)  (-2,0)  (-1,0)  (0,0)   (1,0)   (2,0)   (3,0)
 * r= 1       (-3,1)  (-2,1)  (-1,1)  (0,1)   (1,1)   (2,1)
 * r= 2           (-3,2)  (-2,2)  (-1,2)  (0,2)   (1,2)
 * ```
 *
 * The coordinate is the **identity** of a cell. What it holds (a letter, an icon, an empty
 * slot...) lives outside this class.
 */
data class KeyPosition(val q: Int, val r: Int)

val KEY_POSITION_ORIGIN = KeyPosition(0, 0)

val DIRECTIONS: List<KeyPosition> = listOf(
    KeyPosition(1, 0),   // east
    KeyPosition(0, 1),   // south-east
    KeyPosition(-1, 1),  // south-west
    KeyPosition(-1, 0),  // west
    KeyPosition(0, -1),  // north-west
    KeyPosition(1, -1),  // north-east
)

val KeyPosition.thirdAxis: Int get() = -q - r

/**
 * How far left or right the key is from the middle column, counted in half keys.
 * Negative is left, positive is right, 0 is the middle.
 *
 * It counts half keys because neighboring rows are shifted half a key from each other,
 * so some keys sit between two columns. This keeps the number whole.
 * ```
 *   row above:      -1     1
 *   middle row:  -2     0     2
 *   row below:      -1     1
 * ```
 *
 * @return The key's horizontal position, in half keys.
 */
val KeyPosition.halfKeysFromMiddle: Int get() = 2 * q + r

val KeyPosition.ring: Int get() = distanceTo(KEY_POSITION_ORIGIN)

operator fun KeyPosition.plus(other: KeyPosition): KeyPosition =
    KeyPosition(q + other.q, r + other.r)

operator fun KeyPosition.minus(other: KeyPosition): KeyPosition =
    KeyPosition(q - other.q, r - other.r)

operator fun KeyPosition.times(factor: Int): KeyPosition = KeyPosition(q * factor, r * factor)

fun KeyPosition.distanceTo(otherKeyPosition: KeyPosition): Int {
    val d = this - otherKeyPosition
    return max(abs(d.q), max(abs(d.r), abs(d.thirdAxis)))
}

fun KeyPosition.neighbors(): List<KeyPosition> = DIRECTIONS.map { this + it }

fun hexSpiral(): Sequence<KeyPosition> =
    generateSequence(0) { it + 1 }.flatMap { hexRing(it) }

fun hexRing(radius: Int): List<KeyPosition> {
    require(radius >= 0) { "The radius can't be negative: $radius" }
    if (radius == 0) return listOf(KEY_POSITION_ORIGIN)

    return buildList {
        for (side in DIRECTIONS.indices) {
            var cell = DIRECTIONS[side] * radius
            val step = DIRECTIONS[(side + 2) % DIRECTIONS.size]
            repeat(radius) {
                add(cell)
                cell += step
            }
        }
    }
}
