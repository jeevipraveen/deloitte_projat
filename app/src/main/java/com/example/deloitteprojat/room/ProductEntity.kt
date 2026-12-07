package com.example.deloitteprojat.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(

    @PrimaryKey
    val inventoryItemId: Long,

    val itemNumber: String,
    val name: String
)