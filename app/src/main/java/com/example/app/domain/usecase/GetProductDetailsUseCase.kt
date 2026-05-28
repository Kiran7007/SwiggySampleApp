package com.example.app.domain.usecase

import com.example.app.core.ApiResult
import com.example.app.domain.model.ProductResponse
import com.example.app.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductDetailsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Long): ApiResult<ProductResponse> =
        repository.getProductDetails(id)
}