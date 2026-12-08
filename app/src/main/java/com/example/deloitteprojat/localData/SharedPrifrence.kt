package com.example.deloitteprojat.localData

import android.content.Context

class SharedPrifrence(context: Context) {

    private val sharedPreferences =
        context.getSharedPreferences("UserData", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_USERNAME = "username"
        private const val KEY_PASSWORD = "password"
        private const val KEY_TOKEN = "token"
        private const val KEY_OWNER_PARTY_ID = "ownerPartyId"
        private const val KEY_OWNER_NAME = "ownerName"

        private const val KEY_BU_ID = "buId"
        private const val KEY_BU_NAME = "buName"
        private const val KEY_PartyId = "PartyId"
        private const val KEY_OwnerName = "aOwnerName"


//        private const val KEY_TOKEN = "token"
    }

    fun saveUserData(username: String, password: String, token: String
    ) {
        sharedPreferences.edit()
            .putString(KEY_USERNAME, username)
            .putString(KEY_PASSWORD, password)
            .putString(KEY_TOKEN, token)
            .apply()
    }


    fun saveOwnerData(ownerPartyId: String, ownerName: String) {
        sharedPreferences.edit()
            .putString(KEY_OWNER_PARTY_ID, ownerPartyId)
            .putString(KEY_OWNER_NAME, ownerName)
            .apply()
    }
    fun saveBusinessUnit(buId: Long, buName: String) {
        sharedPreferences.edit()
            .putString(KEY_BU_ID, buId.toString())
            .putString(KEY_BU_NAME, buName)
            .apply()
    }
    fun saveLoginUserAccount(PartyId: Long, OwnerName: String) {
        sharedPreferences.edit()
            .putString(KEY_PartyId, PartyId.toString())
            .putString(KEY_OwnerName, OwnerName)
            .apply()
    }


    fun getAccountPartyId(): String =
        sharedPreferences.getString(KEY_PartyId, "") ?: ""

    fun getAccountOwnerName(): String =
        sharedPreferences.getString(KEY_OwnerName, "") ?: ""

    fun getBUId(): String =
            sharedPreferences.getString(KEY_BU_ID, "") ?: ""

    fun getBUName(): String =
            sharedPreferences.getString(KEY_BU_NAME, "") ?: ""


    fun getOwnerPartyId(): String {
        return sharedPreferences.getString(KEY_OWNER_PARTY_ID, "") ?: ""
    }

    fun getOwnerName(): String {
        return sharedPreferences.getString(KEY_OWNER_NAME, "") ?: ""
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