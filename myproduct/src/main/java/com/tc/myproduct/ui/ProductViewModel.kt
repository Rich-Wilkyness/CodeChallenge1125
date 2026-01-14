package com.tc.myproduct.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tc.myproduct.data.Product
import com.tc.myproduct.domain.ProductUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ProductListUiState {
    object Loading : ProductListUiState()
    data class Success(val products: List<Product>) : ProductListUiState()
    data class Error(val message: String) : ProductListUiState()
    object Empty : ProductListUiState()
}

sealed class ProductUiState {
    object Loading : ProductUiState()
    data class Success(val product: Product) : ProductUiState()
    data class Error(val message: String) : ProductUiState()
}

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val productUsecase: ProductUsecase
) : ViewModel() {

    private val _productUiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val productUiState: StateFlow<ProductUiState> = _productUiState

    var productListUiState: MutableStateFlow<ProductListUiState> =
        MutableStateFlow(ProductListUiState.Loading)
        private set

    init {
        loadProduct(id = 1)
        loadProductList()
    }

    fun loadProduct(id: Int) {
        _productUiState.value = ProductUiState.Loading
        viewModelScope.launch {
            try {
                val result = productUsecase.getProductById(id)
                _productUiState.value = ProductUiState.Success(result)
            } catch (e: Exception) {
                _productUiState.value =
                    ProductUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun loadProductList() {
        productListUiState.value = ProductListUiState.Loading
        viewModelScope.launch {
            try {
                val result = productUsecase.getAllProducts()
                productListUiState.value =
                    if (result.isEmpty()) ProductListUiState.Empty
                    else ProductListUiState.Success(result)
            } catch (e: Exception) {
                productListUiState.value =
                    ProductListUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}