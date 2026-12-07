package com.example.deloitteprojat.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class AccountEntity(

    @PrimaryKey
    val partyId: Long,

    val partyUniqueName: String,
    val partyNumber: String
)