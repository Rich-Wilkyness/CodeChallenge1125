package com.tc.myproduct.data

import com.tc.myproduct.domain.ProductRepository

class ProductRepositoryImpl(
    private val productService: ProductApi
): ProductRepository {

    override suspend fun getAllProducts(): List<Product> {
        return productService.getAllProducts()
    }

    override suspend fun getProductById(id: Int): Product {
        return productService.getProductById(id)
    }

}