package pol.rubiano.eyesensekeyboard.features.chat.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Key
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts.DefaultLayout
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing.Writing
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.presentation.KeyboardSettingsViewModel
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.presentation.components.KeyboardSettingsPanel
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.KeyboardViewModel
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components.KeyboardPanel

@Composable
fun ChatScreen(
    keyboardViewModel: KeyboardViewModel = hiltViewModel(),
    keyboardSettingsViewModel: KeyboardSettingsViewModel = hiltViewModel(),
) {
    val keyboardState by keyboardViewModel.state.collectAsStateWithLifecycle()
    val activeLayout by keyboardSettingsViewModel.activeLayout.collectAsStateWithLifecycle()
    val writing = keyboardState ?: return

    ChatScreenContent(
        state = writing,
        activeLayout = activeLayout,
        onKeyClick = keyboardViewModel::onKeyClick,
        onClearText = keyboardViewModel::onClearText,
        onLanguageToggle = keyboardSettingsViewModel::onLanguageToggle,
        onCloseSettings = keyboardViewModel::onCloseSettings,
    )
}

@Composable
fun ChatScreenContent(
    state: Writing,
    activeLayout: DefaultLayout?,
    onKeyClick: (Key) -> Unit,
    onClearText: () -> Unit,
    onLanguageToggle: (DefaultLayout) -> Unit,
    onCloseSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    KeyboardPanel(
        state = state,
        onKeyClick = onKeyClick,
        onClearText = onClearText,
        modifier = modifier,
    ) { slot ->
        KeyboardSettingsPanel(
            keyGrid = state.keyboard.keyGrid,
            activeLayout = activeLayout,
            onLanguageToggle = onLanguageToggle,
            onClose = onCloseSettings,
            modifier = slot,
        )
    }
}
