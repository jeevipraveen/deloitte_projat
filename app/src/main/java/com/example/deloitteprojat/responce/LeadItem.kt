package com.example.deloitteprojat.responce

import com.google.gson.annotations.SerializedName


data class LeadResponse(
    @SerializedName("items")
    val items: List<LeadItem>
)

data class LeadItem(

    @SerializedName("Name")
    val leadName: String?,

    @SerializedName("LeadNumber")
    val leadNumber: String?,

    @SerializedName("StatusCode")
    val StatusCode: String?,

    @SerializedName("Score")
    val leadSource: Int?,

    @SerializedName("CreationDate")
    val CreationDate: String?,

    @SerializedName("Rank")
    val priority: String?,

    @SerializedName("PrimaryContactCity")
    val city: String?
)
