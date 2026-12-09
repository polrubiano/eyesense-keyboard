package pol.rubiano.eyesensekeyboard.app.presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import pol.rubiano.eyesensekeyboard.R
import pol.rubiano.eyesensekeyboard.features.settings.presentation.SettingsScreen

fun EntryProviderScope<NavKey>.chatEntries() {
    entry<ChatRoute> { Text(stringResource(R.string.chat)) }   // placeholder until ChatScreen exists
}

fun EntryProviderScope<NavKey>.settingsEntries() {
    entry<SettingsRoute> { SettingsScreen() }
}