package com.example.deloitteprojat.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class ContactEntity(

    @PrimaryKey
    val partyId: Long,

    val contactUniqueName: String,
    val partyNumber: String
)