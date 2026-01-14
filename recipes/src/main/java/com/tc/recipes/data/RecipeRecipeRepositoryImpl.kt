package com.tc.recipes.data

import com.tc.recipes.data.local.RecipeDao
import com.tc.recipes.data.remote.RecipeService
import com.tc.recipes.domain.Recipe
import com.tc.recipes.domain.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RecipeRecipeRepositoryImpl(
    private val recipeDao: RecipeDao,
    private val recipeService: RecipeService
): RecipeRepository {

    // ignore this error.
    // we don't suspend functions that return a Flow
    override fun getRecipesFlow(): Flow<List<Recipe>> {
        return recipeDao.getAllRecipesFlow()
            .map { entities ->
                entities.toRecipeList()
            }
    }

    override suspend fun refreshRecipes() {
//        return recipeDao.refreshRecipes()
    }
}