package com.example.app.data.repository

import com.example.app.core.ApiResult
import com.example.app.core.AppError
import com.example.app.data.ProductAPIInterface
import com.example.app.data.mapper.toDomain
import com.example.app.domain.model.ProductResponse
import com.example.app.domain.repository.ProductRepository
import java.net.UnknownHostException
import java.util.concurrent.CancellationException
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val remote: ProductAPIInterface
) : ProductRepository {

    override suspend fun getRepository(): ApiResult<List<ProductResponse>> {
        return try {
            val response = remote.getProductList()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    ApiResult.Success(body.map { it.toDomain() })
                } else {
                    ApiResult.Error(AppError.Unknown("Empty product list"))
                }
            } else {
                ApiResult.Error(AppError.Network(response.code(), response.message()))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: UnknownHostException) {
            ApiResult.Error(AppError.Offline)
        } catch (e: Exception) {
            ApiResult.Error(AppError.Unknown(e.message.orEmpty()))
        }
    }

    override suspend fun getProductDetails(id: Long): ApiResult<ProductResponse> {
        TODO("Not yet implemented")
    }
}