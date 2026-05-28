package com.example.app.feature.productDetails

import androidx.lifecycle.viewModelScope
import com.example.app.core.ApiResult
import com.example.app.core.BaseViewModel
import com.example.app.domain.usecase.ProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ProductListViewModel @Inject constructor(
    private val getProductUseCase: ProductUseCase
) : BaseViewModel<ProductListIntent, ProductListState, ProductListEffect>(
    ProductListState()
) {

    override fun onIntent(intent: ProductListIntent) {
        when (intent) {
            is ProductListIntent.FetchProductList -> getProductList()
            is ProductListIntent.NavigateToDetails -> sendEffect(
                ProductListEffect.NavigateToDetails(
                    title = intent.product.title,
                    description = intent.product.description,
                    image = intent.product.image
                )
            )
        }
    }

    private fun getProductList() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                getProductUseCase()
            }

            when (data) {
                is ApiResult.Success -> {
                    reduce {
                        copy(
                            isLoading = false,
                            errorMessage = null,
                            data = data.data
                        )
                    }
                }

                is ApiResult.Loading -> {
                    reduce {
                        copy(
                            isLoading = true,
                            errorMessage = null
                        )
                    }
                }

                is ApiResult.Error -> {
                    reduce {
                        copy(
                            isLoading = false,
                            errorMessage = errorMessage
                        )
                    }
                }
            }
        }
    }
}