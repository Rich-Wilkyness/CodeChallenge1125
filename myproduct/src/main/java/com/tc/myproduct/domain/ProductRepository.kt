package com.tc.myproduct.domain

import com.tc.myproduct.data.Product

interface ProductRepository {
    suspend fun getProductById(id: Int): Product

    suspend fun getAllProducts(): List<Product>
}