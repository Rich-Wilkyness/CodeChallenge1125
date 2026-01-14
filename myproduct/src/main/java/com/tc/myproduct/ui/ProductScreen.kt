package com.tc.myproduct.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tc.myproduct.data.Product


@Composable
fun ProductScreen(productViewModel: ProductViewModel, modifier: Modifier) {
    val productUiState by productViewModel.productUiState.collectAsState()

    Column(modifier = modifier) {
        when (val state = productUiState) {
            is ProductUiState.Loading -> {
                Text("Is Loading...")
            }
            is ProductUiState.Error -> {
                Text("Error: ${state.message}")
            }
            is ProductUiState.Success -> {
                val p = state.product
                Text("Id: ${p.id}")
                Text("Name: ${p.name}")
                Text("Cost: ${p.cost}")
            }
        }
    }

}

@Composable
fun ProductListScreen(
    productViewModel: ProductViewModel,
    onProductClick: (Product) -> Unit, // navigate to product detail screen
    modifier: Modifier
) {
    val productListUiState by productViewModel.productListUiState.collectAsStateWithLifecycle()

    // initialize data with LaunchedEffect
    // downside -> configuration change causes reload of data
    LaunchedEffect(key1 = true) {
        productViewModel.loadProductList()
    }

    Column(modifier = modifier) {

        /*
when (value) with branches like is Type, value == X, etc.
- typical for handling exhausted state conditions

when { ... } - no parameter, each branch has its own boolean condition
- Use this when each branch can be a different boolean expression, not all based on one value:
         */

        when (val state = productListUiState) {
            is ProductListUiState.Loading ->
                Text("Is Loading...")
            is ProductListUiState.Error ->
                Text("Error: ${state.message}")
            is ProductListUiState.Empty ->
                Text("No Products")
            is ProductListUiState.Success -> {

                /*
LazyColumn uses the key to:
- Keep item state (scroll position, remember state inside rows) when the list changes
- Avoid unnecessary recompositions and item re-creation when you insert/remove/move items
                 */

                LazyColumn() {
                    items(state.products, key = { product -> product.id } ) { product ->
                        ProductItem(product = product, onClick = onProductClick )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductItem(
    product: Product,
    onClick: (Product) -> Unit,
) {
    Card(
        onClick = { onClick(product) }
    ) {
        Column {
            Text("Id: ${product.id}")
            Text("Name: ${product.name}")
            Text("Cost: ${product.cost}")
        }
    }
}