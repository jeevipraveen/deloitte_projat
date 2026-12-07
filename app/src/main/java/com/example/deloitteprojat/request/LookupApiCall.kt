package com.example.deloitteprojat.request

import android.content.Context
import android.util.Log
import com.example.deloitteprojat.response.ChannelTypeResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import com.example.deloitteprojat.room.AppDatabase
import com.example.deloitteprojat.room.ChannelTypeEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LookupApiCall(
    private val context: Context
) {

    fun getChannelTypes(authHeader: String) {

        val query = "LookupType ='MKL_LEAD_CHANNEL_SETID'"

        RetrofitClient.apiService.getStaticLookups(
            authHeader,
            query
        ).enqueue(object : Callback<ChannelTypeResponse> {

            override fun onResponse(
                call: Call<ChannelTypeResponse>,
                response: Response<ChannelTypeResponse>
            ) {

                if (response.isSuccessful) {

                    val data = response.body()?.items ?: emptyList()

                    data.forEach {

                        Log.d(
                            "LOOKUP",
                            "${it.LookupCode} - ${it.Meaning}"
                        )
                    }

                    val entities = data.map {

                        ChannelTypeEntity(
                            lookupType = it.LookupType,
                            lookupCode = it.LookupCode,
                            meaning = it.Meaning,
                            description = it.Description,
                            enabledFlag = it.EnabledFlag,
                            startDateActive = it.StartDateActive,
                            endDateActive = it.EndDateActive,
                            displaySequence = it.DisplaySequence?.toString(),
                            createdBy = it.CreatedBy,
                            creationDate = it.CreationDate,
                            lastUpdateDate = it.LastUpdateDate,
                            lastUpdateLogin = it.LastUpdateLogin,
                            lastUpdatedBy = it.LastUpdatedBy
                        )
                    }

                    CoroutineScope(Dispatchers.IO).launch {

                        AppDatabase
                            .getInstance(context)
                            .appDao()
                            .insertChannelTypes(entities)
                    }

                } else {

                    Log.e(
                        "LOOKUP",
                        "Error: ${response.code()}"
                    )
                }
            }

            override fun onFailure(
                call: Call<ChannelTypeResponse>,
                t: Throwable
            ) {

                Log.e(
                    "LOOKUP",
                    t.message ?: "Unknown Error"
                )
            }
        })
    }
}