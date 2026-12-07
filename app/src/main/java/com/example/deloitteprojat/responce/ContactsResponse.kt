package com.example.deloitteprojat.responce

data class ContactsResponse(
    val items: List<ContactItem>
)

data class ContactItem(
    val ContactUniqueName: String?,
    val PartyId: Long?,
    val PartyNumber: String?
)
