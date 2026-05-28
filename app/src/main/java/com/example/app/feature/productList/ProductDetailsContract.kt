package com.example.app.feature.productList

import com.example.app.core.BaseIntent
import com.example.app.core.BaseUiEffect
import com.example.app.core.BaseUiState
import com.example.app.domain.model.ProductResponse

data class ProductDetailsState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val data: ProductResponse? = null
) : BaseUiState

sealed interface ProductDetailsIntent : BaseIntent {
    data object GetProductDetails : ProductDetailsIntent
}