package com.example.deloitteprojat.request

import android.content.Context

class DashboardApiCall(
    private val context: Context
) {

    fun loadMasterData(authHeader: String) {

        LookupApiCall(context).getChannelTypes(authHeader)

        AccountsApiCall(context).getAccounts(authHeader)

        ContactsApiCall(context).getContacts(authHeader)

        ProductsApiCall(context).getProducts(authHeader)
    }
}