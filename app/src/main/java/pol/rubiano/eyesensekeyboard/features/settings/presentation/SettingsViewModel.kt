package pol.rubiano.eyesensekeyboard.features.settings.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import pol.rubiano.eyesensekeyboard.features.settings.data.SettingsDataStoreManager
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsDataStoreManager: SettingsDataStoreManager
) : ViewModel() {

    val darkThemeEnabled: StateFlow<Boolean> = settingsDataStoreManager.getDarkThemeEnabled()
        .stateIn(viewModelScope, started = SharingStarted.Lazily, initialValue = false)

    val dynamicColorEnabled: StateFlow<Boolean> = settingsDataStoreManager.getDynamicColorEnabled()
        .stateIn(viewModelScope, started = SharingStarted.Lazily, initialValue = false)

    val mediumContrastEnabled: StateFlow<Boolean> = settingsDataStoreManager.getMediumContrastEnabled()
        .stateIn(viewModelScope, started = SharingStarted.Lazily, initialValue = false)

    val highContrastEnabled: StateFlow<Boolean> = settingsDataStoreManager.getHighContrastEnabled()
        .stateIn(viewModelScope, started = SharingStarted.Lazily, initialValue = false)

    fun setDarkThemeEnabled(enabled: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            settingsDataStoreManager.setDarkThemeEnabled(enabled)
        }
    }

    fun setDynamicColorEnabled(enabled: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            settingsDataStoreManager.setDynamicColorEnabled(enabled)
            if (enabled) {
                settingsDataStoreManager.setMediumContrastEnabled(false)
                settingsDataStoreManager.setHighContrastEnabled(false)
            }
        }
    }

    fun setMediumContrastEnabled(enabled: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            settingsDataStoreManager.setMediumContrastEnabled(enabled)
            if (enabled) {
                settingsDataStoreManager.setHighContrastEnabled(false)
                settingsDataStoreManager.setDynamicColorEnabled(false)
            }
        }
    }

    fun setHighContrastEnabled(enabled: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            settingsDataStoreManager.setHighContrastEnabled(enabled)
            if (enabled) {
                settingsDataStoreManager.setMediumContrastEnabled(false)
                settingsDataStoreManager.setDynamicColorEnabled(false)
            }
        }
    }
}