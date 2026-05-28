package com.example.app.domain.repository

import com.example.app.core.ApiResult
import com.example.app.domain.model.ProductResponse

interface ProductRepository {

    suspend fun getRepository(): ApiResult<List<ProductResponse>>

    suspend fun getProductDetails(id: Long): ApiResult<ProductResponse>

}