package com.memorymatch.logic

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsManager(private val context: Context) {
    companion object {
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val THEME_ID = stringPreferencesKey("theme_id")
    }

    val soundEnabledFlow: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[SOUND_ENABLED] ?: true
        }

    val themeIdFlow: Flow<String> = context.dataStore.data
        .map { preferences ->
            preferences[THEME_ID] ?: "DORAEMON"
        }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { settings ->
            settings[SOUND_ENABLED] = enabled
        }
    }

    suspend fun setThemeId(themeId: String) {
        context.dataStore.edit { settings ->
            settings[THEME_ID] = themeId
        }
    }
}
