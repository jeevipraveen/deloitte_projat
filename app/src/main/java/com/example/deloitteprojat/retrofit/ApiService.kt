package com.example.deloitteprojat.retrofit

//import android.telecom.Call

import com.example.deloitteprojat.request.CreateOpportunityRequest
import com.example.deloitteprojat.request.LeadRequest
import com.example.deloitteprojat.request.LoginRequest
import com.example.deloitteprojat.responce.AccountsResponse
import com.example.deloitteprojat.responce.BusinessUnitResponce
import com.example.deloitteprojat.responce.ContactsResponse
import com.example.deloitteprojat.responce.CreateLeadResponse
import com.example.deloitteprojat.responce.DashboardResponse
import com.example.deloitteprojat.responce.LeadItem
import com.example.deloitteprojat.responce.LeadResponse
import com.example.deloitteprojat.responce.LoginAccountsResponse
import com.example.deloitteprojat.responce.LoginResponse
import com.example.deloitteprojat.responce.OpportunitiesResponse
import com.example.deloitteprojat.responce.OpportunityResponse
import com.example.deloitteprojat.responce.ProductsResponse
import com.example.deloitteprojat.response.ChannelTypeResponse
import retrofit2.http.Body
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query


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

    @POST("crmRestApi/resources/11.13.18.05/opportunities/")
    fun CreateOpportunities(
        @Header("Authorization") authorization: String,
        @Body request: CreateOpportunityRequest
    ): Call<OpportunityResponse>


    @GET("crmRestApi/resources/11.13.18.05/fndStaticLookups")
    fun getStaticLookups(
        @Header("Authorization") authorization: String,
        @Query("q") query: String
    ): Call<ChannelTypeResponse>

    @GET("crmRestApi/resources/11.13.18.05/accounts")
    fun getAccounts(
        @Header("Authorization") authorization: String,
        @Query("fields") fields: String = "PartyUniqueName,PartyId,PartyNumber",
        @Query("onlyData") onlyData: Boolean = true
    ): Call<AccountsResponse>

    @GET("crmRestApi/resources/11.13.18.05/products")
    fun getProducts(
        @Header("Authorization") authorization: String,
        @Query("fields") fields: String = "InventoryItemId,ItemNumber,Name",
        @Query("onlyData") onlyData: Boolean = true
    ): Call<ProductsResponse>

    @GET("crmRestApi/resources/11.13.18.05/contacts")
    fun getContacts(
        @Header("Authorization") authorization: String,
        @Query("fields") fields: String = "ContactUniqueName,PartyId,PartyNumber",
        @Query("onlyData") onlyData: Boolean = true
    ): Call<ContactsResponse>

    @GET("crmRestApi/resources/11.13.18.05/accounts")
    fun getLoginUserDetail(
        @Header("Authorization") authorization: String,
        @Query("q") query: String,
        @Query("fields") fields: String = "PartyUniqueName,PartyId,PartyNumber,OwnerName",
        @Query("onlyData") onlyData: Boolean = true
    ): Call<LoginAccountsResponse>


    @GET("crmRestApi/resources/11.13.18.05/crmBusinessUnits")
    fun getbusnesId(
        @Header("Authorization") authorization: String
    ): Call<BusinessUnitResponce>


    @GET("dashboard")
    fun getDashboard(): Call<DashboardResponse>
//    @POST("register")
//    fun register(
//        @Body request: RegisterRequest
//    ): Call<RegisterResponse>
}