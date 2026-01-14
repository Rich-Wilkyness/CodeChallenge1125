package com.tc.recipes.domain

import kotlinx.coroutines.flow.Flow

class GetRecipesUseCase(
    private val recipeRepository: RecipeRepository
) {
    operator fun invoke(): Flow<List<Recipe>> = recipeRepository.getRecipesFlow()
}