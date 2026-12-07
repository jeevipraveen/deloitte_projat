package com.example.deloitteprojat.responce

data class  LoginResponse(
    val items: List<AccountItem>
)

data class AccountItem(
    val PartyId: Long,
    val PartyNumber: String,
    val OrganizationName: String,
    val OwnerName: String?,
    val OwnerId: String?,
    val OwnerPartyId: String?,
    val OwnerEmailAddress: String?
)