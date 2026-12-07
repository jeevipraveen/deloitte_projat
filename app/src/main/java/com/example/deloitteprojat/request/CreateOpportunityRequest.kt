package com.example.deloitteprojat.request

data class CreateOpportunityRequest(
    val Name: String,
    val TargetPartyId: String,
    val CurrencyCode: String,
    val BranchID_c: String,
    val PrimaryOrganizationId: String,
    val SalesMethodId: String,
    val SalesStageId: String,
    val EffectiveDate: String
)
