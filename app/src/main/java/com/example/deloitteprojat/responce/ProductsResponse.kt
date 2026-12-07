package com.example.deloitteprojat.responce

data class ProductsResponse(
    val items: List<ProductItem>
)

data class ProductItem(
    val InventoryItemId: Long?,
    val ItemNumber: String?,
    val Name: String?
)