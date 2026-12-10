package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys

import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts.KeyboardLayout

data class Keyboard(
    private val keygrid: KeyGrid,
    val layout: KeyboardLayout,
    private val withSpaceBar: Boolean = true,
) {
    private val spaceBarCells: Set<KeyPosition> =
        if (withSpaceBar) spaceBarCells(leftover = keygrid.cells.size - layout.keys.size) else emptySet()

    private val cells: Map<KeyPosition, KeyAssignment> =
        keygrid.cells.filterNot { it in spaceBarCells }.zip(layout.keys).toMap() +
            spaceBarCells.associateWith { KeyAssignment.Text(" ") }

    val keyGrid: KeyGrid =
        keygrid.copy(merged = if (spaceBarCells.size > 1) listOf(spaceBarCells) else emptyList())

    fun assignmentOf(key: Key): KeyAssignment? = when (key) {
        is Key.Single -> cells[key.position]
        is Key.Wide -> cells[key.positions.first()]
        is Key.Corner -> layout.corners[key.corner]?.let { KeyAssignment.Function(it) }
    }

    private fun spaceBarCells(leftover: Int): Set<KeyPosition> {
        val bottom = keygrid.cells.maxOf { it.r }
        val bottomRow = keygrid.cells.filter { it.r == bottom }.sortedByDescending { it.q }
        return bottomRow.take(leftover.coerceIn(1, bottomRow.size)).toSet()
    }
}
