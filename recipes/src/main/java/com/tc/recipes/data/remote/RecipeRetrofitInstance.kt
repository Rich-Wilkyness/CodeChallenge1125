package com.tc.recipes.data.remote

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RecipeRetrofitInstance {

    const val BASE_URL = "https://dummyjson.com/"
    const val LIST_ENDPOINT = "recipes"

    // can add okhttp later

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val RecipeInstance: RecipeService by lazy {
        retrofit.create(RecipeService::class.java)
    }
}