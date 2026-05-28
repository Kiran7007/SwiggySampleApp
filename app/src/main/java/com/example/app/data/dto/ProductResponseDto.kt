package com.example.app.data.dto

import androidx.annotation.Keep
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class ProductResponseDto(
    val id: Long,
    val title: String?,
    val price: String?,
    val description: String?,
    val image: String?,
    val category: String?
)