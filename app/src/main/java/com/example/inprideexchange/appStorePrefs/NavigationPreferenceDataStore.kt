package com.example.inprideexchange.appThemeScreen

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.appStorePrefs.CryptoManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


private val Context.navDataStore by preferencesDataStore(Constants.NAV_PREFS)

class NavigationPreferenceDataStore(private val context: Context) {

    private val cryptoManager = CryptoManager(context)

    companion object {
        private val LAST_SOURCE_KEY = stringPreferencesKey(Constants.NAV_LAST_SOURCE)

       /// private val PHONE_KEY = stringPreferencesKey("encrypted_phone")

        // 🔹 Prefix for encrypted values
        private const val ENCRYPTED_PREFIX = "enc_"

    }

    /* ---------------- NAV SOURCE ---------------- */

    suspend fun saveLastSource(screenRoute: String) {
        context.navDataStore.edit { prefs ->
            prefs[LAST_SOURCE_KEY] = screenRoute
        }
    }

    val getLastSource: Flow<String> = context.navDataStore.data.map { prefs ->
        prefs[LAST_SOURCE_KEY] ?: ""
    }



    suspend fun removeNonEncrypted(vararg keys: String) {
        context.navDataStore.edit { prefs ->
            keys.forEach { key ->
                prefs.remove(stringPreferencesKey(key))
            }
        }
    }


    suspend fun clearAllNonEncrypted() {
        context.navDataStore.edit { prefs ->
            prefs.asMap().keys
                .filterNot { it.name.startsWith(ENCRYPTED_PREFIX) }
                .forEach { prefs.remove(it) }
        }
    }



    /* ---------------- GENERIC ENCRYPTED MAP ---------------- */

    private fun encryptedKey(key: String): Preferences.Key<String> =
        stringPreferencesKey("$ENCRYPTED_PREFIX$key")

    suspend fun putEncrypted(key: String, value: String) {
        val encryptedValue = cryptoManager.encrypt(value)
        context.navDataStore.edit { prefs ->
            prefs[encryptedKey(key)] = encryptedValue
        }
    }

    fun getEncrypted(
        key: String,
        default: String = ""
    ): Flow<String> =
        context.navDataStore.data.map { prefs ->
            val encrypted = prefs[encryptedKey(key)] ?: return@map default
            cryptoManager.decrypt(encrypted)
        }

    suspend fun removeEncrypted(key: String) {
        context.navDataStore.edit { prefs ->
            prefs.remove(encryptedKey(key))
        }
    }

    suspend fun clearAllEncrypted() {
        context.navDataStore.edit { prefs ->
            prefs.asMap().keys
                .filter { it.name.startsWith(ENCRYPTED_PREFIX) }
                .forEach { prefs.remove(it) }
        }
    }

}

