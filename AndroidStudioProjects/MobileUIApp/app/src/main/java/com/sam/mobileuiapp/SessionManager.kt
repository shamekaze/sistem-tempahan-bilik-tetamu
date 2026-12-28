package com.sam.mobileuiapp

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_USER_ID = "user_id"
        private const val KEY_FULL_NAME = "full_name"
        private const val KEY_EMAIL = "email"
        private const val KEY_MOBILE = "mobile"
        private const val KEY_REG_DATE = "reg_date"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }

    fun saveSession(userId: String, fullName: String, email: String, mobile: String, regDate: String) {
        val editor = prefs.edit()
        editor.putString(KEY_USER_ID, userId)
        editor.putString(KEY_FULL_NAME, fullName)
        editor.putString(KEY_EMAIL, email)
        editor.putString(KEY_MOBILE, mobile)
        editor.putString(KEY_REG_DATE, regDate)
        editor.putBoolean(KEY_IS_LOGGED_IN, true)
        editor.apply()
    }

    fun updateProfile(fullName: String, mobile: String) {
        val editor = prefs.edit()
        editor.putString(KEY_FULL_NAME, fullName)
        editor.putString(KEY_MOBILE, mobile)
        editor.apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getUserId(): String? {
        return prefs.getString(KEY_USER_ID, null)
    }

    fun getFullName(): String? {
        return prefs.getString(KEY_FULL_NAME, "")
    }

    fun getEmail(): String? {
        return prefs.getString(KEY_EMAIL, "")
    }

    fun getMobile(): String? {
        return prefs.getString(KEY_MOBILE, "")
    }

    fun getRegDate(): String? {
        return prefs.getString(KEY_REG_DATE, "")
    }

    fun clearSession() {
        val editor = prefs.edit()
        editor.clear()
        editor.apply()
    }
}
