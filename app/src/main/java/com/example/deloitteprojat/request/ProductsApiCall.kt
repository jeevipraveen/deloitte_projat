package com.example.deloitteprojat.request

import android.content.Context
import android.util.Log
import com.example.deloitteprojat.responce.ProductsResponse
import com.example.deloitteprojat.retrofit.RetrofitClient
import com.example.deloitteprojat.room.AppDatabase
import com.example.deloitteprojat.room.ProductEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductsApiCall(
    private val context: Context
) {

    fun getProducts(authHeader: String) {

        RetrofitClient.apiService.getProducts(authHeader)
            .enqueue(object : Callback<ProductsResponse> {

                override fun onResponse(
                    call: Call<ProductsResponse>,
                    response: Response<ProductsResponse>
                ) {

                    if (response.isSuccessful) {

                        val products = response.body()?.items ?: emptyList()

                        products.forEach { product ->

                            Log.d("PRODUCT", "ID: ${product.InventoryItemId}")
                            Log.d("PRODUCT", "Item Number: ${product.ItemNumber}")
                            Log.d("PRODUCT", "Name: ${product.Name}")
                        }

                        val entities = products.map {

                            ProductEntity(
                                inventoryItemId = it.InventoryItemId ?: 0L,
                                itemNumber = it.ItemNumber ?: "",
                                name = it.Name ?: ""
                            )
                        }

                        CoroutineScope(Dispatchers.IO).launch {

                            AppDatabase
                                .getInstance(context)
                                .appDao()
                                .insertProducts(entities)
                        }

                    } else {

                        Log.e(
                            "PRODUCT",
                            "Error Code: ${response.code()}"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<ProductsResponse>,
                    t: Throwable
                ) {

                    Log.e(
                        "PRODUCT",
                        t.message ?: "Unknown Error"
                    )
                }
            })
    }
}