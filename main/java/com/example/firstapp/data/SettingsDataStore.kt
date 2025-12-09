package com.example.firstapp.data

import android.content.Context
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.settingsDataStore by preferencesDataStore(name = "settings")

@Singleton
class SettingsDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        private val SORTING_ORDER_KEY = stringPreferencesKey("sorting_order")
        private val SELECTED_DATE_KEY = longPreferencesKey("selected_date")
    }

    val sortingOrder: Flow<String> =
        context.settingsDataStore.data.map { preferences ->
            preferences[SORTING_ORDER_KEY] ?: "date_asc"
        }

    val selectedDate: Flow<Long> =
        context.settingsDataStore.data.map { preferences ->
            preferences[SELECTED_DATE_KEY] ?: System.currentTimeMillis()
        }

    suspend fun saveSortingOrder(order: String) {
        context.settingsDataStore.edit { preferences ->
            preferences[SORTING_ORDER_KEY] = order
        }
    }

    suspend fun saveSelectedDate(date: Long) {
        context.settingsDataStore.edit { preferences ->
            preferences[SELECTED_DATE_KEY] = date
        }
    }
}
