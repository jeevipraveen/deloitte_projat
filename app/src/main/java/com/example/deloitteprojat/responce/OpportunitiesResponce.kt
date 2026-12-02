package com.example.deloitteprojat.responce

data class OpportunitiesResponse(
    val items: List<OpportunityItem>?
)

data class OpportunityItem(
    val BudgetAvailableDate: String?,
    val BudgetedFlag: Boolean?,
    val PrimaryOrganizationId: Long?,
    val ChampionFlag: Boolean?,
    val ConflictId: Int?,
    val CreatedBy: String?,
    val CreationDate: String?,
    val CurrencyCode: String?,
    val LastUpdateDate: String?,
    val LastUpdatedBy: String?,
    val Name: String?,
    val OptyId: Long?,
    val OptyNumber: String?,
    val StatusCode: String?,
    val TargetPartyName: String?,
    val SalesMethod: String?,
    val SalesStage: String?,
    val PhaseCd: String?,
    val Revenue: Int?,
    val WinProb: Int?,
    val PartyName1: String?,
    val EmailAddress: String?,
    val ForecastCategory: String?,
    val ProcessName_c: String?,
    val Priority_c: String?,
    val BranchID_c: String?,
    val Amount_c: Int?,
    val ApprovalProcessStatus_c: String?,
    val HBL_Source_c: String?,
    val HBL_Opportunit_Type_c: String?
)