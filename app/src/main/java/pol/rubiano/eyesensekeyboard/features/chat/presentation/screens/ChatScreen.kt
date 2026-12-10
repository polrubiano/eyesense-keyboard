package pol.rubiano.eyesensekeyboard.features.chat.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Key
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing.Writing
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.KeyboardViewModel
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components.KeyboardPanel

@Composable
fun ChatScreen(viewModel: KeyboardViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ChatScreenContent(
        state = state,
        onKeyClick = viewModel::onKeyClick,
        onClearText = viewModel::onClearText,
    )
}

@Composable
fun ChatScreenContent(
    state: Writing,
    onKeyClick: (Key) -> Unit,
    onClearText: () -> Unit,
    modifier: Modifier = Modifier,
) {
    KeyboardPanel(
        state = state,
        onKeyClick = onKeyClick,
        onClearText = onClearText,
        modifier = modifier,
    )
}
