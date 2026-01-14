package com.tc.myproduct.data

import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApi {

    @GET("product")
    suspend fun getProductById(@Query("id") id: Int): Product

    @GET("product")
    suspend fun getAllProducts(): List<Product>
}