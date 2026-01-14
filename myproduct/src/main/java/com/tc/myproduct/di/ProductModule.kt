package com.tc.myproduct.di

import com.tc.myproduct.data.ProductApi
import com.tc.myproduct.data.ProductRepositoryImpl
import com.tc.myproduct.domain.ProductRepository
import com.tc.myproduct.domain.ProductUsecase
import com.tc.network.di.ProductRetrofit
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

// base url = "https://api.product.com/"

@Module
@InstallIn(SingletonComponent::class)
object ProductModule {

    @Provides
    @Singleton
    fun provideProductApi(
        @ProductRetrofit retrofit: Retrofit
    ): ProductApi = retrofit.create(ProductApi::class.java)

    @Provides
    @Singleton
    fun provideProductRepository(
        api: ProductApi
    ): ProductRepository = ProductRepositoryImpl(api)

    @Provides
    @Singleton
    fun provideProductUsecase(
        repository: ProductRepository
    ): ProductUsecase = ProductUsecase(repository)
}

