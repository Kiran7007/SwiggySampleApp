package com.example.app.data.mapper

import com.example.app.data.dto.ProductResponseDto
import com.example.app.domain.model.ProductResponse

fun ProductResponseDto.toDomain() = ProductResponse(
    id = id,
    title = title.orEmpty(),
    description = description.orEmpty(),
    category = category.orEmpty(),
    price = price.orEmpty(),
    image = image.orEmpty()
)