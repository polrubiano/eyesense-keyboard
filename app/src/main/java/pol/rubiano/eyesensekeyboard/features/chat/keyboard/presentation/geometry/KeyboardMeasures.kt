package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry

import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.DIRECTIONS
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Key
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyGrid
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyPosition
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.halfKeysFromMiddle
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.plus
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.visibleRowsAroundCenter
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private val SQRT3 = sqrt(3f)

class KeyboardMeasures(val keyGrid: KeyGrid, val hexRadius: Float) {

    init {
        require(hexRadius > 0f) { "The hexagon radius must be positive: $hexRadius" }
    }

    private val rows = keyGrid.visibleRowsAroundCenter

    val hexWidth: Float = SQRT3 * hexRadius

    val inradius: Float = hexWidth / 2f

    val rowHeight: Float = 1.5f * hexRadius

    val width: Float = (2 * keyGrid.rings + 1) * hexWidth

    val height: Float = (3 * rows + 2) * hexRadius

    val origin: Point = Point(width / 2f, height / 2f)

    fun center(coord: KeyPosition): Point = Point(
        x = origin.x + hexWidth * (coord.q + coord.r / 2f),
        y = origin.y + rowHeight * coord.r,
    )

    fun hexCorners(coord: KeyPosition): List<Point> {
        val c = center(coord)
        return VERTEX_ANGLES.map { angle ->
            Point(c.x + hexRadius * cos(angle), c.y + hexRadius * sin(angle))
        }
    }

    companion object {
        private val VERTEX_ANGLES: List<Float> =
            (0 until 6).map { i -> ((60 * i - 30) * PI / 180.0).toFloat() }

        fun fit(keyGrid: KeyGrid, availableWidth: Float, availableHeight: Float): KeyboardMeasures {
            val radiusByWidth = availableWidth / ((2 * keyGrid.rings + 1) * SQRT3)
            val radiusByHeight = availableHeight / (3 * keyGrid.visibleRowsAroundCenter + 2)
            return KeyboardMeasures(keyGrid, min(radiusByWidth, radiusByHeight))
        }
    }
}

fun KeyboardMeasures.keyAt(point: Point): Key? {
    if (point.x !in 0f..width || point.y !in 0f..height) return null

    keyGrid.slotOf(pixelToHex(point))?.let { return it }

    val nearest = keyGrid.ownedCells.minBy { center(it).distanceTo(point) }
    return keyGrid.slotOf(nearest)
}

private fun KeyboardMeasures.pixelToHex(point: Point): KeyPosition {
    val x = point.x - origin.x
    val y = point.y - origin.y
    val r = (2f / 3f) * y / hexRadius
    val q = (SQRT3 / 3f * x - y / 3f) / hexRadius
    return hexRound(q, r)
}

private fun hexRound(q: Float, r: Float): KeyPosition {
    val s = -q - r
    var rq = q.roundToInt()
    var rr = r.roundToInt()
    val rs = s.roundToInt()

    val dq = abs(rq - q)
    val dr = abs(rr - r)
    val ds = abs(rs - s)

    if (dq > dr && dq > ds) {
        rq = -rr - rs
    } else if (dr > ds) {
        rr = -rq - rs
    }
    return KeyPosition(rq, rr)
}

fun KeyboardMeasures.outline(key: Key): KeyOutline = when (key) {
    is Key.Single -> KeyOutline(
        corners = hexCorners(key.position),
        labelCenter = center(key.position),
        labelRadius = inradius,
    )

    is Key.Wide -> {
        KeyOutline(
            corners = regionOutline(key.positions),
            labelCenter = key.positions.map { center(it) }.average(),
            labelRadius = inradius,
        )
    }

    is Key.Corner -> {
        val cells = keyGrid.cornerCells.getValue(key.corner)
        val wholeCell = cells.minBy { abs(it.halfKeysFromMiddle) }
        KeyOutline(
            corners = regionOutline(cells).clippedTo(width, height),
            labelCenter = center(wholeCell),
            labelRadius = inradius,
        )
    }
}

private fun List<Point>.average(): Point =
    Point(map { it.x }.average().toFloat(), map { it.y }.average().toFloat())

private fun KeyboardMeasures.regionOutline(cells: Set<KeyPosition>): List<Point> {
    require(cells.isNotEmpty()) { "A region needs at least one cell" }

    val sides = HashMap<HexVertex, Pair<HexVertex, Point>>()
    cells.forEach { cell ->
        val corners = hexCorners(cell)
        DIRECTIONS.forEachIndexed { i, direction ->
            if (cell + direction !in cells) {
                sides[cell.vertex(i)] = cell.vertex((i + 1) % 6) to corners[i]
            }
        }
    }

    val outline = mutableListOf<Point>()
    val start = sides.keys.first()
    var vertex = start
    do {
        val (next, point) = sides[vertex] ?: error("Broken outline: $cells")
        outline += point
        vertex = next
    } while (vertex != start)

    require(outline.size == sides.size) { "The cells must form a single piece with no holes: $cells" }
    return outline
}

private data class HexVertex(val x: Int, val y: Int)

private val VERTEX_OFFSETS: List<HexVertex> = listOf(
    HexVertex(1, -1), HexVertex(1, 1), HexVertex(0, 2),
    HexVertex(-1, 1), HexVertex(-1, -1), HexVertex(0, -2),
)

private fun KeyPosition.vertex(i: Int): HexVertex {
    val offset = VERTEX_OFFSETS[i]
    return HexVertex(2 * q + r + offset.x, 3 * r + offset.y)
}
