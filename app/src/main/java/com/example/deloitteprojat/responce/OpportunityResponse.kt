package com.example.deloitteprojat.responce

data class OpportunityResponse(
    val items: List<OpportunityResItem>?,
    val count: Int?,
    val hasMore: Boolean?,
    val limit: Int?,
    val offset: Int?
)

data class OpportunityResItem(
    val OptyId: Long?,
    val OptyNumber: String?,
    val Name: String?,
    val StatusCode: String?,
    val TargetPartyId: Long?,
    val TargetPartyName: String?,
    val SalesMethod: String?,
    val SalesStage: String?,
    val EffectiveDate: String?,
    val Revenue: Double?,
    val WinProb: Int?,
    val ForecastCategory: String?,
    val Priority_c: String?,
    val BranchID_c: String?,
    val HBL_Source_c: String?,
    val HBL_Opportunit_Type_c: String?,
    val CreationDate: String?,
    val LastUpdateDate: String?,
    val CurrencyCode: String?
)