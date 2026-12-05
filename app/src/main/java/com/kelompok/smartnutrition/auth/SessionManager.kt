package com.kelompok.smartnutrition.auth

import android.content.Context

class SessionManager(context: Context) {

    private val prefs = context.getSharedPreferences(
        PREF_NAME,
        Context.MODE_PRIVATE
    )

    // Menyimpan session pengguna
    fun saveSession(token: String, name: String, email: String) {
        prefs.edit()
            .putString(KEY_TOKEN, token)
            .putString(KEY_NAME, name)
            .putString(KEY_EMAIL, email)
            .apply()
    }

    // Memperbarui profil pengguna
    fun updateProfile(name: String, email: String) {
        prefs.edit()
            .putString(KEY_NAME, name)
            .putString(KEY_EMAIL, email)
            .apply()
    }

    // Mengambil token
    fun getToken(): String? {
        return prefs.getString(KEY_TOKEN, null)
    }

    // Mengambil nama
    fun getName(): String? {
        return prefs.getString(KEY_NAME, null)
    }

    // Mengambil email
    fun getEmail(): String? {
        return prefs.getString(KEY_EMAIL, null)
    }

    // Mengecek status login
    fun isLoggedIn(): Boolean {
        return !getToken().isNullOrEmpty()
    }

    // Menghapus session saat logout
    fun clearSession() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREF_NAME = "smart_nutrition_session"
        private const val KEY_TOKEN = "token"
        private const val KEY_NAME = "name"
        private const val KEY_EMAIL = "email"
    }
}