package com.example.app.feature.productList

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.app.core.ApiResult
import com.example.app.core.BaseViewModel
import com.example.app.domain.usecase.GetProductDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ProductDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getProductUseCase: GetProductDetailsUseCase
) : BaseViewModel<ProductDetailsIntent, ProductDetailsState, Nothing>(
    initialState = ProductDetailsState()
) {

    override fun onIntent(intent: ProductDetailsIntent) {
        when(intent) {
            is ProductDetailsIntent.GetProductDetails -> getProductDetails(1)
        }
    }

    private fun getProductDetails(id: Long) {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                getProductUseCase(id)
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

    private companion object {
        fun init(savedStateHandle: SavedStateHandle) {
        }
    }
}