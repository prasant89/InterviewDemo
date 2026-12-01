package com.prasant.interviewdemo.product.data.remote

import com.prasant.interviewdemo.product.data.model.ProductDto
import retrofit2.http.GET

interface ProductApi {
    @GET("products")
    suspend fun getAllProducts(): List<ProductDto>
}