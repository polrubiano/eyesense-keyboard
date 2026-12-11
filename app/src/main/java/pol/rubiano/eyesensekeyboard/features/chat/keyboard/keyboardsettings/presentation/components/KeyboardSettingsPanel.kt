package pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import pol.rubiano.eyesensekeyboard.R
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyGrid
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts.DefaultLayout
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.geometry.KeyboardMeasures

const val SETTING_ROWS = TAB_SLOTS - 1

private val GAP = 4.dp

@Composable
fun KeyboardSettingsPanel(
    keyGrid: KeyGrid,
    activeLayout: DefaultLayout?,
    onLanguageToggle: (DefaultLayout) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val sections = listOf(languageSection(activeLayout)) + placeholderSections
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val rows = sections[selected].rows

    BoxWithConstraints(modifier, contentAlignment = Alignment.CenterStart) {
        val density = LocalDensity.current
        val measures = KeyboardMeasures.fit(keyGrid, constraints.maxWidth.toFloat(), constraints.maxHeight.toFloat())
        val hexHeight = with(density) { measures.hexWidth.toDp() }
        val hexWidth = hexHeight * FLAT_HEXAGON_ASPECT

        Box {
            SettingsTabs(
                tabs = sections.map { it.tab },
                selected = selected,
                onTabClick = { selected = it },
                onClose = onClose,
                tabSize = DpSize(hexWidth, hexHeight),
            )
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(start = hexWidth * (1 - FLAT_HEXAGON_NOTCH_DEPTH) + GAP, top = hexHeight / 2),
                verticalArrangement = Arrangement.spacedBy(GAP),
            ) {
                val rowModifier = Modifier.fillMaxWidth().height(hexHeight - GAP)
                rows.forEachIndexed { index, row ->
                    SettingRow(
                        row,
                        onToggle = {
                            if (selected == LANGUAGE_TAB) onLanguageToggle(DefaultLayout.entries[index])
                        },
                        modifier = rowModifier,
                    )
                }
                repeat(SETTING_ROWS - rows.size) { Spacer(rowModifier) }
            }
        }
    }
}

data class SettingsSection(val tab: SettingsTab, val rows: List<SettingRowState>) {
    init {
        require(rows.size <= SETTING_ROWS) { "${rows.size} rows don't fit in $SETTING_ROWS" }
    }
}

private const val LANGUAGE_TAB = 0

private fun languageSection(active: DefaultLayout?) = SettingsSection(
    SettingsTab(R.drawable.ic_language, R.string.settings_tab_language),
    if (active == null) emptyList()
    else DefaultLayout.entries.map { SettingRowState(it.layout.name, checked = it == active) },
)

private val placeholderSections = listOf(
    SettingsSection(
        SettingsTab(R.drawable.ic_speak_text, R.string.settings_tab_sample_2),
        listOf(
            SettingRowState("Opción 2 · 1", checked = false),
            SettingRowState("Opción 2 · 2", checked = true),
            SettingRowState("Opción 2 · 3", checked = false),
        ),
    ),
    SettingsSection(
        SettingsTab(R.drawable.ic_mood, R.string.settings_tab_sample_3),
        listOf(
            SettingRowState("Opción 3 · 1", checked = true),
            SettingRowState("Opción 3 · 2", checked = false),
            SettingRowState("Opción 3 · 3", checked = true),
        ),
    ),
)
