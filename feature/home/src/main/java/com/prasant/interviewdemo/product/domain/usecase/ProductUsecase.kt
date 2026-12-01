package com.prasant.interviewdemo.product.domain.usecase

import com.prasant.interviewdemo.product.domain.model.Product
import com.prasant.interviewdemo.product.domain.repository.ProductRepository
import javax.inject.Inject

class ProductUsecase @Inject constructor(
    val repository: ProductRepository
){
    suspend operator fun invoke(): Result<List<Product>>{
        return repository.getAllProducts()
    }
}
