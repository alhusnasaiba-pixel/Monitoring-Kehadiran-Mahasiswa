package com.monitoringkehadiran.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("session_pref", Context.MODE_PRIVATE)

    companion object {
        const val KEY_IS_LOGIN = "is_login"
        const val KEY_USER_ID = "user_id"
        const val KEY_USER_NIM = "user_nim"
        const val KEY_USER_NAME = "user_name"
        const val KEY_USER_EMAIL = "user_email"
    }

    fun saveSession(id: Int, nim: String, nama: String, email: String) {
        prefs.edit().apply {
            putBoolean(KEY_IS_LOGIN, true)
            putInt(KEY_USER_ID, id)
            putString(KEY_USER_NIM, nim)
            putString(KEY_USER_NAME, nama)
            putString(KEY_USER_EMAIL, email)
            apply()
        }
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGIN, false)

    fun getUserId(): Int = prefs.getInt(KEY_USER_ID, -1)
    fun getUserNim(): String = prefs.getString(KEY_USER_NIM, "") ?: ""
    fun getUserName(): String = prefs.getString(KEY_USER_NAME, "") ?: ""
    fun getUserEmail(): String = prefs.getString(KEY_USER_EMAIL, "") ?: ""

    fun logout() {
        prefs.edit().clear().apply()
    }
}