package com.prasant.interviewdemo.product.data.model

import com.google.gson.annotations.SerializedName

data class ProductDto(
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("title")
    val title: String? = null,
    @SerializedName("price")
    val price: Double? = null,
    @SerializedName("description")
    val description: String? = null,
    @SerializedName("category")
    val category: String? = null,
    @SerializedName("image")
    val image: String? = null,
    @SerializedName("rating")
    val ratingData: RatingDto? = null
)

data class RatingDto(
    @SerializedName("rate")
    val rate: Double? = null,
    @SerializedName("count")
    val count: Int? = null
)
