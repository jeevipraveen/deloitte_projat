package com.example.deloitteprojat.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "channel_types")
data class ChannelTypeEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val lookupType: String?,
    val lookupCode: String?,
    val meaning: String?,
    val description: String?,
    val enabledFlag: String?,
    val startDateActive: String?,
    val endDateActive: String?,
    val displaySequence: String?,
    val createdBy: String?,
    val creationDate: String?,
    val lastUpdateDate: String?,
    val lastUpdateLogin: String?,
    val lastUpdatedBy: String?
)