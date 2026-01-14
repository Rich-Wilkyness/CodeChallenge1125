package com.tc.myproduct.domain

import com.tc.myproduct.data.Product

class ProductUsecase(
    private val productRepository: ProductRepository
) {
    suspend fun getProductById(id: Int): Product {
        return productRepository.getProductById(id)
    }

    suspend fun getAllProducts(): List<Product> {
        return productRepository.getAllProducts()
    }
}