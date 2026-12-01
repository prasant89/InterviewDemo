package com.prasant.interviewdemo.product.presentation

import com.prasant.interviewdemo.product.domain.model.Product

data class ProductUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val products: List<Product> = emptyList()
)
