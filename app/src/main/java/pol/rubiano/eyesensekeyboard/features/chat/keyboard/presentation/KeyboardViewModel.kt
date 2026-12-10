package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Key
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAction
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAssignment
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyGrid
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Keyboard
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts.DefaultLayouts
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing.Writing
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing.pressed
import javax.inject.Inject

@HiltViewModel
class KeyboardViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(
        Writing(Keyboard(KeyGrid.EYESENSE, DefaultLayouts.SPANISH)),
    )
    val state: StateFlow<Writing> = _state.asStateFlow()

    fun onKeyClick(key: Key) {
        _state.update { it.pressed(it.keyboard.assignmentOf(key)) }
    }

    fun onClearText() {
        _state.update { it.pressed(KeyAssignment.Function(KeyAction.ClearText)) }
    }

    fun onCloseSettings() {
        _state.update { it.copy(settingsOpen = false) }
    }
}
