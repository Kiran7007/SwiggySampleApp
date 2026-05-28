package com.example.app.core

sealed interface ApiResult<out T> {
    data object Loading : ApiResult<Nothing>
    data class Error(val error: AppError) : ApiResult<Nothing>
    data class Success<T>(val data: T) : ApiResult<T>
}

sealed interface AppError {
    data object Offline : AppError
    data class Unknown(val message: String) : AppError
    data class Network(val code: Int, val message: String) : AppError
}