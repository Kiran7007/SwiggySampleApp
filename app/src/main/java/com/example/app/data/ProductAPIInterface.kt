package com.example.app.data

import com.example.app.data.dto.ProductResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductAPIInterface {

    // https://fakestoreapi.com/products?limit={LIMIT}
    @GET("products")
    suspend fun getProductList(
        @Query("limit") limit: Int = 30
    ): Response<List<ProductResponseDto>>
}