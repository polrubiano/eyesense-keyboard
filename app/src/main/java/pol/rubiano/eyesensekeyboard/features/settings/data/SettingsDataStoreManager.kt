package pol.rubiano.eyesensekeyboard.features.settings.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "app_settings")

@Singleton
class SettingsDataStoreManager @Inject constructor(
    @ApplicationContext context: Context
) {
    private val dataStore = context.settingsDataStore

    private object PreferenceKeys {
        val DARK_THEME_ENABLED = booleanPreferencesKey("dark_theme_enabled")
        val DYNAMIC_COLOR_ENABLED = booleanPreferencesKey("dynamic_color_enabled")
        val MEDIUM_CONTRAST_ENABLED = booleanPreferencesKey("medium_contrast_enabled")
        val HIGH_CONTRAST_ENABLED = booleanPreferencesKey("high_contrast_enabled")
    }

    /**
     * The stored preferences, falling back to empty ones (all defaults) when the
     * file can't be read, so a disk error doesn't crash the app on start.
     * Only IOException is recovered: anything else is a bug and is rethrown.
     */
    private val storedPreferences: Flow<Preferences> = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }

    fun getDarkThemeEnabled(): Flow<Boolean> = storedPreferences.map { preferences ->
        preferences[PreferenceKeys.DARK_THEME_ENABLED] ?: false
    }

    fun getDynamicColorEnabled(): Flow<Boolean> = storedPreferences.map { preferences ->
        preferences[PreferenceKeys.DYNAMIC_COLOR_ENABLED] ?: false
    }

    fun getMediumContrastEnabled(): Flow<Boolean> = storedPreferences.map { preferences ->
        preferences[PreferenceKeys.MEDIUM_CONTRAST_ENABLED] ?: false
    }

    fun getHighContrastEnabled(): Flow<Boolean> = storedPreferences.map { preferences ->
        preferences[PreferenceKeys.HIGH_CONTRAST_ENABLED] ?: false
    }

    suspend fun setDarkThemeEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.DARK_THEME_ENABLED] = enabled
        }
    }

    suspend fun setDynamicColorEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.DYNAMIC_COLOR_ENABLED] = enabled
        }
    }

    suspend fun setMediumContrastEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.MEDIUM_CONTRAST_ENABLED] = enabled
        }
    }

    suspend fun setHighContrastEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.HIGH_CONTRAST_ENABLED] = enabled
        }
    }
}