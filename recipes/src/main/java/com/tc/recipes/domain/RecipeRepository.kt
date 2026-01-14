package com.tc.recipes.domain

import kotlinx.coroutines.flow.Flow

interface RecipeRepository {

    fun getRecipesFlow(): Flow<List<Recipe>>
    suspend fun refreshRecipes()
}