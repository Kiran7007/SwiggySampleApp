package com.example.app.domain.model

import androidx.annotation.Keep

data class ProductResponse(
    val id: Long,
    val title: String,
    val price: String,
    val description: String,
    val image: String,
    val category: String
)
