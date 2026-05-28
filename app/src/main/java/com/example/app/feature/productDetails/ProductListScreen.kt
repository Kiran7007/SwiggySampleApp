package com.example.app.feature.productDetails

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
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


@Composable
fun ProductListRoute(
    modifier: Modifier = Modifier,
    viewModel: ProductListViewModel = hiltViewModel(),
    onItem: (String, String, String) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect {
            when (it) {
                is ProductListEffect.NavigateToDetails -> onItem(it.title, it.description, it.image)
            }
        }
    }

    LaunchedEffect(Unit) {
        viewModel.onIntent(ProductListIntent.FetchProductList)
    }

    ProductListScreen(
        modifier = modifier.fillMaxSize(),
        state = state,
        onIntent = viewModel::onIntent
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    modifier: Modifier = Modifier,
    state: ProductListState,
    onIntent: (ProductListIntent) -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Product List") }
            )
        }
    ) { paddingValues ->
        when {
            state.isLoading -> Box(modifier = Modifier.fillMaxSize()) {
                CircularProgressIndicator()
            }

            !state.errorMessage.isNullOrEmpty() -> Box(modifier = Modifier.fillMaxSize()) {
                Text(state.errorMessage)
            }

            else -> {
                LazyColumn(Modifier.padding(paddingValues)) {
                    items(state.data, { it.id }) {
                        RowItem(
                            modifier = Modifier.clickable {
                                onIntent(ProductListIntent.NavigateToDetails(it))
                            },
                            product = it
                        )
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

