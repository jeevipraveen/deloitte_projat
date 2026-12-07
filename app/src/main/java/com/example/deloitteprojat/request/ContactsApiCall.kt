package com.example.deloitteprojat.request

import android.content.Context
import android.util.Log
import com.example.deloitteprojat.responce.ContactsResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import com.example.deloitteprojat.room.AppDatabase
import com.example.deloitteprojat.room.ContactEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ContactsApiCall(
    private val context: Context
) {

    fun getContacts(authHeader: String) {

        RetrofitClient.apiService.getContacts(authHeader)
            .enqueue(object : Callback<ContactsResponse> {

                override fun onResponse(
                    call: Call<ContactsResponse>,
                    response: Response<ContactsResponse>
                ) {

                    if (response.isSuccessful) {

                        val contacts = response.body()?.items ?: emptyList()

                        contacts.forEach { contact ->

                            Log.d(
                                "CONTACT",
                                "${contact.ContactUniqueName} - ${contact.PartyId}"
                            )
                        }

                        val entities = contacts.map {

                            ContactEntity(
                                partyId = it.PartyId ?: 0L,
                                contactUniqueName = it.ContactUniqueName ?: "",
                                partyNumber = it.PartyNumber ?: ""
                            )
                        }

                        CoroutineScope(Dispatchers.IO).launch {

                            AppDatabase
                                .getInstance(context)
                                .appDao()
                                .insertContacts(entities)
                        }

                    } else {

                        Log.e(
                            "CONTACT",
                            "Error: ${response.code()}"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<ContactsResponse>,
                    t: Throwable
                ) {

                    Log.e(
                        "CONTACT",
                        t.message ?: "Unknown Error"
                    )
                }
            })
    }
}