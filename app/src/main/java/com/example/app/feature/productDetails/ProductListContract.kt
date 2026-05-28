package com.example.app.feature.productDetails

import com.example.app.core.BaseIntent
import com.example.app.core.BaseUiEffect
import com.example.app.core.BaseUiState
import com.example.app.domain.model.ProductResponse

data class ProductListState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val data: List<ProductResponse> = emptyList()
) : BaseUiState

sealed interface ProductListIntent : BaseIntent {
    data object FetchProductList : ProductListIntent
    data class NavigateToDetails(val product: ProductResponse) : ProductListIntent
}

sealed interface ProductListEffect : BaseUiEffect {
    data class NavigateToDetails(
        val title: String,
        val description: String,
        val image: String
    ) : ProductListEffect
}