package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys

import kotlin.collections.plus
import kotlin.math.abs

data class KeyGrid(
    val rowsAroundCenter: Int,
    val rings: Int,
    val merged: List<Set<KeyPosition>> = emptyList(),
) {

    init {
        require(rowsAroundCenter >= 0) { "rowsAroundCenter can't be negative: $rowsAroundCenter" }
        require(rings >= 0) { "rings can't be negative: $rings" }
    }

    val cells: List<KeyPosition> = hexSpiral()
        .takeWhile { it.ring <= rings }
        .filter { abs(it.r) <= rowsAroundCenter }
        .toList()

    private val gridCellsSet: Set<KeyPosition> = cells.toSet()

    init {
        merged.forEach { group ->
            require(group.size >= 2) { "A merged group needs at least 2 hexagons: $group" }
            val outside = group.filterNot { it in gridCellsSet }
            require(outside.isEmpty()) { "Merged hexagons outside the panel: $outside" }
            require(group.isSinglePiece()) { "A merged group must be a single piece: $group" }
        }
        val all = merged.flatten()
        require(all.size == all.toSet().size) { "Merged groups can't overlap: $merged" }
    }

    private val groupOf: Map<KeyPosition, Set<KeyPosition>> =
        merged.flatMap { group -> group.map { it to group } }.toMap()

    private fun hexSlotOf(coord: KeyPosition): Key =
        groupOf[coord]?.let { Key.Wide(it) } ?: Key.Single(coord)

    val slots: List<Key> = cells.map(::hexSlotOf).distinct() + KEY_GRID_CORNERS

    val cornerCells: Map<CornerKey, Set<KeyPosition>> =
        CornerKey.entries.associateWith { position ->
            val limit = 2 * rings + 1
            (1..visibleRowsAroundCenter).flatMap { distance ->
                val r = if (position.isTop) -distance else distance
                (-limit..limit)
                    .map { q -> KeyPosition(q, r) }
                    .filter { it !in gridCellsSet && abs(it.halfKeysFromMiddle) <= limit }
                    .filter { (it.halfKeysFromMiddle < 0) == position.isLeft }
            }.toSet()
        }

    private val owners: Map<KeyPosition, Key> =
        cells.associateWith(::hexSlotOf) +
                cornerCells.flatMap { (position, coords) ->
                    coords.map { it to Key.Corner(position) }
                }

    val ownedCells: Set<KeyPosition> get() = owners.keys

    fun slotOf(position: KeyPosition): Key? = owners[position]

    operator fun contains(position: KeyPosition): Boolean = position in gridCellsSet

    companion object {
        val EYESENSE = KeyGrid(rowsAroundCenter = 2, rings = 3)
    }
}

val KEY_GRID_CORNERS: List<Key.Corner> = CornerKey.entries.map {
    Key.Corner(it)
}

val KeyGrid.visibleRowsAroundCenter: Int get() = minOf(rowsAroundCenter, rings)

private fun Set<KeyPosition>.isSinglePiece(): Boolean {
    val reached = mutableSetOf(first())
    val pending = ArrayDeque(reached)
    while (pending.isNotEmpty()) {
        pending.removeFirst().neighbors()
            .filter { it in this && reached.add(it) }
            .forEach { pending.addLast(it) }
    }
    return reached.size == size
}
