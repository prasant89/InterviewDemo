package com.prasant.interviewdemo.product.data.model

import com.prasant.interviewdemo.product.domain.model.Product
import com.prasant.interviewdemo.product.domain.model.RatingData

object ProductMapper {
    fun ProductDto.toDomain(): Product {
        return Product(
            id = id ?: 0,
            title = title.orEmpty(),
            price = price ?: 0.0,
            description = description.orEmpty(),
            category = category.orEmpty(),
            image = image.orEmpty(),
            ratingData = RatingData(
                rate = ratingData?.rate ?: 0.0,
                count = ratingData?.count ?: 0
            )
        )
    }

    fun List<ProductDto>.toDomain(): List<Product> {
        return this.map { it.toDomain() }
    }
}
