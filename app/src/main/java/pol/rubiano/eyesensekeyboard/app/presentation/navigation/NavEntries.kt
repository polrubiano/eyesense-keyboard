package pol.rubiano.eyesensekeyboard.app.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import pol.rubiano.eyesensekeyboard.features.settings.presentation.SettingsScreen
import pol.rubiano.eyesensekeyboard.features.settings.presentation.SettingsViewModel

fun EntryProviderScope<NavKey>.settingsEntries(settingsViewModel: SettingsViewModel) {
    entry<SettingsRoute> { SettingsScreen(settingsViewModel = settingsViewModel) }
}