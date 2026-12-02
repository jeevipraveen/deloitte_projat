package com.example.deloitteprojat.responce

data class CreateLeadResponse(
    val LeadId: Long,
    val LeadNumber: String,
    val Name: String,
    val StatusCode: String,
    val ChannelType: String,
    val CustomerId: Long,
    val CustomerID_c: String,
    val OwnerId: Long,
    val OwnerPartyName: String,
    val BusinessUnitId: Long,
    val LeadCreatedFor_c: String,
    val CreationDate: String,
    val LastUpdateDate: String,
    val OpportunityName: String,
    val OrganizationName: String?,
    val OwnerEmail_c: String?
)