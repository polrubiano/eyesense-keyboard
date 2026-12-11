package pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts.DefaultLayout
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.data.KeyboardSettingsDataStoreManager
import javax.inject.Inject

@HiltViewModel
class KeyboardSettingsViewModel @Inject constructor(
    private val keyboardSettings: KeyboardSettingsDataStoreManager,
) : ViewModel() {

    val activeLayout: StateFlow<DefaultLayout?> = keyboardSettings.getLayout()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun onLanguageToggle(layout: DefaultLayout) {
        viewModelScope.launch { keyboardSettings.setLayout(layout) }
    }
}
