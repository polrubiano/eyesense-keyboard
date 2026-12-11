package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Key
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAction
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAssignment
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyGrid
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Keyboard
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing.Writing
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing.pressed
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.data.KeyboardSettingsDataStoreManager
import javax.inject.Inject

@HiltViewModel
class KeyboardViewModel @Inject constructor(
    keyboardSettings: KeyboardSettingsDataStoreManager,
) : ViewModel() {

    private val _state = MutableStateFlow<Writing?>(null)
    val state: StateFlow<Writing?> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            keyboardSettings.getLayout()
                .map { layout -> Keyboard(KeyGrid.EYESENSE, layout.layout) }
                .collect { keyboard ->
                    _state.update { it?.copy(base = keyboard) ?: Writing(keyboard) }
                }
        }
    }

    fun onKeyClick(key: Key) {
        _state.update { it?.pressed(it.keyboard.assignmentOf(key)) }
    }

    fun onClearText() {
        _state.update { it?.pressed(KeyAssignment.Function(KeyAction.ClearText)) }
    }

    fun onCloseSettings() {
        _state.update { it?.copy(settingsOpen = false) }
    }
}
