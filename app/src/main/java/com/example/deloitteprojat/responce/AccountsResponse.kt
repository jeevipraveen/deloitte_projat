package com.example.deloitteprojat.responce

data class AccountsResponse(
    val items: List<AccountItemlist>,
    val count: Int?,
    val hasMore: Boolean?,
    val limit: Int?,
    val offset: Int?,
    val links: List<LinkItem>?
)

data class AccountItemlist(
    val PartyUniqueName: String?,
    val PartyId: Long?,
    val PartyNumber: String?
)

data class LinkItem(
    val rel: String?,
    val href: String?,
    val name: String?,
    val kind: String?
)
