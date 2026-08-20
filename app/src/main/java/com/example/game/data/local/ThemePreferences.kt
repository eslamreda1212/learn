package com.example.game.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences as DataStorePreferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<DataStorePreferences> by preferencesDataStore(name = "settings")

class ThemePreferences(
    private val context: Context
) {
    private val keyDarkTheme = booleanPreferencesKey("dark_theme")

    val isDarkThemeFlow: Flow<Boolean> = context.dataStore.data
        .map { prefs: DataStorePreferences ->
            prefs[keyDarkTheme] ?: true
        }

    suspend fun setDarkTheme(isDarkTheme: Boolean) {
        context.dataStore.edit { prefs: androidx.datastore.preferences.core.MutablePreferences ->
            prefs[keyDarkTheme] = isDarkTheme
        }
    }
}
