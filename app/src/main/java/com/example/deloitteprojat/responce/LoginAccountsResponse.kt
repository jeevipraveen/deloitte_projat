package com.example.deloitteprojat.responce

data class LoginAccountsResponse(
    val items: List<LoginAccountItemlist> = emptyList()
)

data class LoginAccountItemlist(
    val PartyUniqueName: String?,
    val PartyId: Long?,
    val PartyNumber: String?,
    val OwnerName: String?
)