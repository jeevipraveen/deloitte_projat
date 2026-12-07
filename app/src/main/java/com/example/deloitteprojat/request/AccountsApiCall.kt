package com.example.deloitteprojat.request

import android.content.Context
import android.util.Log
import com.example.deloitteprojat.responce.AccountsResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import com.example.deloitteprojat.room.AccountEntity
import com.example.deloitteprojat.room.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AccountsApiCall(
    private val context: Context
) {

    fun getAccounts(authHeader: String) {

        RetrofitClient.apiService.getAccounts(authHeader)
            .enqueue(object : Callback<AccountsResponse> {

                override fun onResponse(
                    call: Call<AccountsResponse>,
                    response: Response<AccountsResponse>
                ) {

                    if (response.isSuccessful) {

                        val accounts = response.body()?.items ?: emptyList()

                        accounts.forEach { account ->

                            Log.d(
                                "ACCOUNT",
                                "${account.PartyUniqueName} - ${account.PartyId}"
                            )
                        }

                        val accountEntities = accounts.map { account ->

                            AccountEntity(
                                partyId = account.PartyId ?: 0L,
                                partyUniqueName = account.PartyUniqueName ?: "",
                                partyNumber = account.PartyNumber ?: ""
                            )
                        }

                        CoroutineScope(Dispatchers.IO).launch {

                            AppDatabase
                                .getInstance(context)
                                .appDao()
                                .insertAccounts(accountEntities)

                            Log.d(
                                "ACCOUNT_DB",
                                "Saved ${accountEntities.size} accounts"
                            )
                        }

                    } else {

                        Log.e(
                            "ACCOUNT",
                            "Error: ${response.code()}"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<AccountsResponse>,
                    t: Throwable
                ) {

                    Log.e(
                        "ACCOUNT",
                        t.message ?: "Unknown Error"
                    )
                }
            })
    }
}