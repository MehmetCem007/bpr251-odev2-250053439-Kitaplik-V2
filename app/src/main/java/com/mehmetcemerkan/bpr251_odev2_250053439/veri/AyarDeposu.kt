package com.mehmetcemerkan.bpr251_odev2_250053439.veri

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "ayarlar")

class AyarDeposu(private val context: Context) {

    private val SECILI_TUR_KEY = stringPreferencesKey("secili_tur")

    val seciliTurFlow: Flow<String> = context.dataStore.data
        .map { preferences ->
            preferences[SECILI_TUR_KEY] ?: "Tümü"
        }

    suspend fun seciliTurKaydet(tur: String) {
        context.dataStore.edit { preferences ->
            preferences[SECILI_TUR_KEY] = tur
        }
    }
}
