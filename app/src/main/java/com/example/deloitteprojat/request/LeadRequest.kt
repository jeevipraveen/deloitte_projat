package com.example.deloitteprojat.request

data class LeadRequest(
    val LeadCreatedFor_c: String,
    val StatusCode: String,
    val OwnerId: String,
    val BusinessUnitId: String,
    val CustomerID_c: String,
    val ChannelType: String,
    val Name: String,
    val CustomerId: String
)