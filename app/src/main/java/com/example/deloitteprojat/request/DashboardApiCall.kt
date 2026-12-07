
package com.example.deloitteprojat.request

import android.content.Context
import android.util.Log
import com.example.deloitteprojat.localData.SharedPrifrence
import com.example.deloitteprojat.responce.BusinessUnitResponce
import com.example.deloitteprojat.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardApiCall(
    private val context: Context
) {

    fun loadMasterData(authHeader: String) {

        val sharedPreference = SharedPrifrence(context)

        // Load other master data
        LookupApiCall(context).getChannelTypes(authHeader)
        AccountsApiCall(context).getAccounts(authHeader)
        ContactsApiCall(context).getContacts(authHeader)
        ProductsApiCall(context).getProducts(authHeader)

        // Get Business Unit API
    }
}
