package com.example.inprideexchange.appStorePrefs

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class CryptoManager(context: Context) {

    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val cryptoPrefs = EncryptedSharedPreferences.create(
        context,
        "crypto_temp_store",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun encrypt(value: String): String {
        cryptoPrefs.edit().putString("temp", value).apply()
        val encrypted = cryptoPrefs.all["temp"].toString()
        cryptoPrefs.edit().clear().apply()
        return encrypted
    }

    fun decrypt(encryptedValue: String): String {
        cryptoPrefs.edit().putString("temp", encryptedValue).apply()
        val decrypted = cryptoPrefs.getString("temp", "") ?: ""
        cryptoPrefs.edit().clear().apply()
        return decrypted
    }
}
