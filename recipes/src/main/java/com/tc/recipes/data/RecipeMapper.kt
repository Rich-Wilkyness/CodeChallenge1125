package com.tc.recipes.data

import com.tc.recipes.data.local.RecipeEntity
import com.tc.recipes.domain.Recipe


fun RecipeDto.toRecipeEntity(): RecipeEntity {

    val recipeEntity = RecipeEntity(
        id = id,
        title = name, // TODO: I believe these are the same?
        cuisine = cuisine,
        image = image.toByteArray()
    )
    return recipeEntity
}

fun List<RecipeDto>.toRecipeEntityList(): List<RecipeEntity> {
    return this.map { it.toRecipeEntity() }
}

// ---------------------------------------------------

fun RecipeEntity.toRecipe(): Recipe {

    val recipe = Recipe(
        id = id,
        title = title,
        cuisine = cuisine,
        image = image
    )
    return recipe
}

fun List<RecipeEntity>.toRecipeList(): List<Recipe> {
    return this.map { it.toRecipe() }
}