package com.tc.codechallenge1125

import com.tc.codechallenge1125.di.domain.ProductUsecase
import com.tc.codechallenge1125.di.ui.ProductViewModel
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations

class ProductViewModelTest {

    @Mock
    lateinit var productUsecase: ProductUsecase

    private lateinit var productViewModel: ProductViewModel


    @Before
    fun setUp() {

        // need to mock the DI usecase
        MockitoAnnotations.openMocks(this)

        productViewModel = ProductViewModel(productUsecase = productUsecase)
    }

    @Test
    fun testViewModel() = runBlocking {
        productViewModel.loadProductList()
    }
}