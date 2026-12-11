package pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.presentation.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import pol.rubiano.eyesensekeyboard.R

/** A settings tab: the icon its hexagon shows and what TalkBack reads. */
data class SettingsTab(@DrawableRes val drawable: Int, @StringRes val description: Int)

/**
 * How many hexagons the column holds, close included. Fixed on purpose: free slots keep their
 * space, so adding a tab later doesn't move anything the eye has already learnt. 4 hexagons
 * leave 3 notches between them: one per setting row ([SETTING_ROWS]).
 */
const val TAB_SLOTS = 4

/**
 * The column of lying-down hexagon tabs, stacked with no gap so the notches between them are
 * exact:
 * ```
 * ⬣ tabs[0]     ← selected: filled + border (never colour alone)
 * ⬣ tabs[1]
 * ·  (free)     ← keeps its space, draws nothing
 * ⬣ ✕           ← always the last slot: closes the settings
 * ```
 * [tabSize] is each hexagon's box: √3·r tall for the keyboard key's radius r, and
 * [FLAT_HEXAGON_ASPECT] times that wide.
 */
@Composable
fun SettingsTabs(
    tabs: List<SettingsTab>,
    selected: Int,
    onTabClick: (Int) -> Unit,
    onClose: () -> Unit,
    tabSize: DpSize,
    modifier: Modifier = Modifier,
) {
    require(tabs.size < TAB_SLOTS) { "${tabs.size} tabs + close don't fit in $TAB_SLOTS slots" }
    val slot = Modifier.size(tabSize)

    Column(modifier) {
        tabs.forEachIndexed { index, tab ->
            TabHexagon(
                drawable = tab.drawable,
                description = stringResource(tab.description),
                selected = index == selected,
                role = Role.Tab,
                onClick = { onTabClick(index) },
                modifier = slot,
            )
        }
        repeat(TAB_SLOTS - 1 - tabs.size) { Spacer(slot) }
        TabHexagon(
            drawable = R.drawable.ic_close,
            description = stringResource(R.string.settings_close),
            selected = false,
            role = Role.Button,
            onClick = onClose,
            modifier = slot,
        )
    }
}

/** Space between the slot and the drawn hexagon, so neighbours don't touch. */
private val TAB_INSET = 2.dp

@Composable
private fun TabHexagon(
    @DrawableRes drawable: Int,
    description: String,
    selected: Boolean,
    role: Role,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier
            // The slot is exact; the drawn hexagon shrinks a little so neighbours don't touch.
            // More sideways than up and down, so the box keeps the hexagon's proportions.
            .padding(horizontal = TAB_INSET * FLAT_HEXAGON_ASPECT, vertical = TAB_INSET)
            .clip(FlatHexagonShape)
            .background(if (selected) colors.surface else colors.surfaceVariant)
            .then(if (selected) Modifier.border(2.dp, colors.primary, FlatHexagonShape) else Modifier)
            .semantics { this.selected = selected }
            .clickable(role = role, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(drawable),
            contentDescription = description,
            tint = if (selected) colors.primary else colors.onSurfaceVariant,
        )
    }
}
