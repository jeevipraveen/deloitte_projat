package com.example.deloitteprojat.retrofit

//import android.telecom.Call
import com.example.deloitteprojat.request.LeadRequest
import com.example.deloitteprojat.request.LoginRequest
import com.example.deloitteprojat.responce.CreateLeadResponse
import com.example.deloitteprojat.responce.DashboardResponse
import com.example.deloitteprojat.responce.LeadItem
import com.example.deloitteprojat.responce.LeadResponse
import com.example.deloitteprojat.responce.LoginResponse
import com.example.deloitteprojat.responce.OpportunitiesResponse
import retrofit2.http.Body
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {

//    @POST("login")
//    fun login(
//        @Body request: LoginRequest
//    ): Call<LoginResponse>


    @GET("crmRestApi/resources/latest/accounts")
    fun login(
        @Header("Authorization") authorization: String
    ): Call<LoginResponse>

    @GET("crmRestApi/resources/11.13.18.05/leads/")
    fun Lead(
        @Header("Authorization") authorization: String
    ): Call<LeadResponse>

    @GET("crmRestApi/resources/11.13.18.05/opportunities/")
    fun Opportunities(
        @Header("Authorization") authorization: String
    ): Call<OpportunitiesResponse>

    @POST("crmRestApi/resources/11.13.18.05/leads/")
    fun LeadDetails(
        @Header("Authorization") authorization: String,
        @Body request: LeadRequest
    ): Call<LeadResponse>

    @POST("crmRestApi/resources/11.13.18.05/leads/")
    fun CreateLead(
        @Header("Authorization") authorization: String,
        @Body request: LeadRequest
    ): Call<CreateLeadResponse>


    @GET("dashboard")
    fun getDashboard(): Call<DashboardResponse>
//    @POST("register")
//    fun register(
//        @Body request: RegisterRequest
//    ): Call<RegisterResponse>
}