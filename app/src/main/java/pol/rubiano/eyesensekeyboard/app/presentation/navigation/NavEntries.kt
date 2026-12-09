package pol.rubiano.eyesensekeyboard.app.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import pol.rubiano.eyesensekeyboard.features.chat.presentation.screens.ChatScreen
import pol.rubiano.eyesensekeyboard.features.home.presentation.screens.HomeScreen
import pol.rubiano.eyesensekeyboard.features.settings.presentation.SettingsScreen

fun EntryProviderScope<NavKey>.homeEntries() {
    entry<HomeRoute> { HomeScreen() }
}

fun EntryProviderScope<NavKey>.chatEntries() {
    entry<ChatRoute> { ChatScreen() }
}

fun EntryProviderScope<NavKey>.settingsEntries() {
    entry<SettingsRoute> { SettingsScreen() }
}