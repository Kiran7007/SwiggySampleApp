package com.example.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.app.core.AppRoute
import com.example.app.feature.productDetails.ProductListRoute
import com.example.app.feature.productList.ProductDetailsRoute
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()

            NavHost(
                modifier = Modifier.fillMaxSize(),
                navController = navController,
                startDestination = AppRoute.ProductList
            ) {
                composable<AppRoute.ProductList> {
                    ProductListRoute { title, description, image ->
                        navController.navigate(AppRoute.ProductDetails(title, description, image))
                    }
                }

                composable<AppRoute.ProductDetails> {
                    ProductDetailsRoute {
                        navController.navigateUp()
                    }
                }
            }
        }
    }
}
