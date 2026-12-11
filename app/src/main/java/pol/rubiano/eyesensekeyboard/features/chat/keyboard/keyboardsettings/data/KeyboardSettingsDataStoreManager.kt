package pol.rubiano.eyesensekeyboard.features.chat.keyboard.keyboardsettings.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.layouts.DefaultLayout
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.keyboardSettingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "keyboard_settings")

@Singleton
class KeyboardSettingsDataStoreManager @Inject constructor(
    @ApplicationContext context: Context
) {
    private val dataStore = context.keyboardSettingsDataStore

    private object PreferenceKeys {
        val LAYOUT = stringPreferencesKey("layout")
    }

    private val storedPreferences: Flow<Preferences> = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }

    fun getLayout(): Flow<DefaultLayout> = storedPreferences.map { preferences ->
        preferences[PreferenceKeys.LAYOUT]
            ?.let { name -> DefaultLayout.entries.firstOrNull { it.name == name } }
            ?: DefaultLayout.DEFAULT
    }

    suspend fun setLayout(layout: DefaultLayout) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.LAYOUT] = layout.name
        }
    }
}