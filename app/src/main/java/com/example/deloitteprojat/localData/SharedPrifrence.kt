package com.example.deloitteprojat.localData

import android.content.Context

class SharedPrifrence(context: Context) {

    private val sharedPreferences =
        context.getSharedPreferences("UserData", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_USERNAME = "username"
        private const val KEY_PASSWORD = "password"
        private const val KEY_TOKEN = "token"
    }

    fun saveUserData(
        username: String,
        password: String,
        token: String
    ) {
        sharedPreferences.edit()
            .putString(KEY_USERNAME, username)
            .putString(KEY_PASSWORD, password)
            .putString(KEY_TOKEN, token)
            .apply()
    }

    fun getUsername(): String {
        return sharedPreferences.getString(KEY_USERNAME, "") ?: ""
    }

    fun getPassword(): String {
        return sharedPreferences.getString(KEY_PASSWORD, "") ?: ""
    }

    fun getToken(): String {
        return sharedPreferences.getString(KEY_TOKEN, "") ?: ""
    }

    fun clearData() {
        sharedPreferences.edit().clear().apply()
    }

    fun isLogin(): Boolean {
        return getToken().isNotEmpty()
    }
}