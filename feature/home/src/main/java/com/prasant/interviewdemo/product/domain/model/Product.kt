package com.prasant.interviewdemo.product.domain.model

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val ratingData: RatingData
)

data class RatingData(
    val rate: Double,
    val count: Int
)
