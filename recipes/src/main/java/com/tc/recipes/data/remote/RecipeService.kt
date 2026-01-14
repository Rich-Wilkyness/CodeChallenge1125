package com.tc.recipes.data.remote

import com.tc.recipes.data.RecipeDto
import retrofit2.http.GET

interface RecipeService {

    @GET("recipes")
    suspend fun getAllRecipes(): List<RecipeDto>
}