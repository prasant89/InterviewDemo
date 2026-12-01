package com.prasant.interviewdemo.product.data.repository

import com.prasant.interviewdemo.product.data.model.ProductMapper.toDomain
import com.prasant.interviewdemo.product.data.remote.ProductApi
import com.prasant.interviewdemo.product.domain.model.Product
import com.prasant.interviewdemo.product.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    val api: ProductApi
) : ProductRepository {
    override suspend fun getAllProducts(): Result<List<Product>> {
        return try {
            val response = api.getAllProducts().toDomain()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
