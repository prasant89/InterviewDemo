package com.prasant.interviewdemo.product.domain.repository

import com.prasant.interviewdemo.product.domain.model.Product

interface ProductRepository {
    suspend fun getAllProducts(): Result<List<Product>>
}