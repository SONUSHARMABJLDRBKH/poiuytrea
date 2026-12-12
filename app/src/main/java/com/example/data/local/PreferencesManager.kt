package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "dimaag_prefs")

enum class AppLanguage(val shortLabel: String, val displayLabel: String) {
    HINGLISH("HING", "Hinglish"),
    HINDI("हिं", "हिंदी"),
    ENGLISH("ENG", "English");

    fun next(): AppLanguage = when (this) {
        HINGLISH -> HINDI
        HINDI -> ENGLISH
        ENGLISH -> HINGLISH
    }
}

data class UserPreferences(
    val activeUserId: Long? = null,
    val language: AppLanguage = AppLanguage.HINGLISH,
    val soundEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true
)

class PreferencesManager(private val context: Context) {
    private object Keys {
        val ACTIVE_USER_ID = longPreferencesKey("active_user_id")
        val LANGUAGE = stringPreferencesKey("app_language")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val rawId = prefs[Keys.ACTIVE_USER_ID]
        val langName = prefs[Keys.LANGUAGE] ?: AppLanguage.HINGLISH.name
        val language = AppLanguage.entries.firstOrNull { it.name == langName } ?: AppLanguage.HINGLISH
        UserPreferences(
            activeUserId = if (rawId != null && rawId > 0L) rawId else null,
            language = language,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true
        )
    }

    suspend fun setActiveUserId(userId: Long?) {
        context.dataStore.edit { prefs ->
            if (userId == null || userId <= 0L) {
                prefs.remove(Keys.ACTIVE_USER_ID)
            } else {
                prefs[Keys.ACTIVE_USER_ID] = userId
            }
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.name
        }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.SOUND_ENABLED] = enabled
        }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.HAPTICS_ENABLED] = enabled
        }
    }
}
