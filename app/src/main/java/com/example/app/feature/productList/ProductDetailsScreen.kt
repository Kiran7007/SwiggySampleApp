package com.example.app.feature.productList

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.app.domain.model.ProductResponse
import com.example.app.feature.productDetails.ProductListIntent


@Composable
fun ProductDetailsRoute(
    modifier: Modifier = Modifier,
    viewModel: ProductDetailsViewModel = hiltViewModel(),
    onBackPressed: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    ProductListScreen(
        modifier = modifier.fillMaxSize(),
        state = state,
        onBackPressed = onBackPressed
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    modifier: Modifier = Modifier,
    state: ProductDetailsState,
    onBackPressed: () -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Product List") },
                navigationIcon = {
                    IconButton(onBackPressed) {
                        Icon(
                            Icons.Default.ArrowBack, ""
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(modifier.padding(paddingValues)) {
            when {
                state.isLoading -> Box(modifier = Modifier.fillMaxSize()) {
                    CircularProgressIndicator()
                }

                !state.errorMessage.isNullOrEmpty() -> Box(modifier = Modifier.fillMaxSize()) {
                    Text(state.errorMessage)
                }

                else -> {
                    Column(modifier = Modifier.fillMaxSize()) {
                        state.data?.let {
                            RowItem(product = state.data)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RowItem(
    modifier: Modifier = Modifier,
    product: ProductResponse
) {
    Card(modifier) {
        Row {
            AsyncImage(
                product.image,
                "image"
            )
            Column {
                Text(product.title)
                Text(product.price)
                Text(product.description)
            }
        }

    }
}

