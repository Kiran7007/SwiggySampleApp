package com.example.app.core

import kotlinx.serialization.Serializable


@Serializable
sealed interface AppRoute {


    @Serializable
    data object ProductList : AppRoute

    @Serializable
    data class ProductDetails(val title: String, val description: String, val image: String) :
        AppRoute

}