package pol.rubiano.eyesensekeyboard.features.settings.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import pol.rubiano.eyesensekeyboard.features.settings.data.SettingsDataStoreManager
import javax.inject.Inject

data class ThemeState(
    val darkTheme: Boolean,
    val dynamicColor: Boolean,
    val mediumContrast: Boolean,
    val highContrast: Boolean,
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsDataStoreManager: SettingsDataStoreManager
) : ViewModel() {

    val themeState: StateFlow<ThemeState?> = combine(
        settingsDataStoreManager.getDarkThemeEnabled(),
        settingsDataStoreManager.getDynamicColorEnabled(),
        settingsDataStoreManager.getMediumContrastEnabled(),
        settingsDataStoreManager.getHighContrastEnabled(),
        ::ThemeState
    ).stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val darkThemeEnabled: StateFlow<Boolean> = settingsDataStoreManager.getDarkThemeEnabled()
        .stateIn(
            viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    val dynamicColorEnabled: StateFlow<Boolean> = settingsDataStoreManager.getDynamicColorEnabled()
        .stateIn(
            viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    val mediumContrastEnabled: StateFlow<Boolean> =
        settingsDataStoreManager.getMediumContrastEnabled()
            .stateIn(
                viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = false
            )

    val highContrastEnabled: StateFlow<Boolean> = settingsDataStoreManager.getHighContrastEnabled()
        .stateIn(
            viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    fun setDarkThemeEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsDataStoreManager.setDarkThemeEnabled(enabled)
        }
    }

    fun setDynamicColorEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsDataStoreManager.setDynamicColorEnabled(enabled)
            if (enabled) {
                settingsDataStoreManager.setMediumContrastEnabled(false)
                settingsDataStoreManager.setHighContrastEnabled(false)
            }
        }
    }

    fun setMediumContrastEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsDataStoreManager.setMediumContrastEnabled(enabled)
            if (enabled) {
                settingsDataStoreManager.setHighContrastEnabled(false)
                settingsDataStoreManager.setDynamicColorEnabled(false)
            }
        }
    }

    fun setHighContrastEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsDataStoreManager.setHighContrastEnabled(enabled)
            if (enabled) {
                settingsDataStoreManager.setMediumContrastEnabled(false)
                settingsDataStoreManager.setDynamicColorEnabled(false)
            }
        }
    }
}