package com.example.deloitteprojat.repository

import androidx.lifecycle.MutableLiveData
import com.example.deloitteprojat.responce.DashboardResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardRepository {

    fun getDashboard(): MutableLiveData<DashboardResponse> {

        val data = MutableLiveData<DashboardResponse>()

        RetrofitClient.apiService.getDashboard()
            .enqueue(object : Callback<DashboardResponse> {

                override fun onResponse(
                    call: Call<DashboardResponse>,
                    response: Response<DashboardResponse>
                ) {
                    response.body()?.let {
                        data.value = it
                    }
                }

                override fun onFailure(
                    call: Call<DashboardResponse>,
                    t: Throwable
                ) {
                }
            })

        return data
    }
}