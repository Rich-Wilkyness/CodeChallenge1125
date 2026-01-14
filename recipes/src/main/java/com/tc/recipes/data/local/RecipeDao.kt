package com.tc.recipes.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {

    // functions that return a Flow cannot be suspended
    // Flow is already asynchronous
    @Query("SELECT * FROM recipe_table")
    fun getAllRecipesFlow(): Flow<List<RecipeEntity>>

    @Insert
    suspend fun addAllRecipes(recipes: List<RecipeEntity>)

    @Query("DELETE FROM recipe_table")
    suspend fun deleteAllRecipes()

    @Transaction
    suspend fun refreshRecipes(recipes: List<RecipeEntity>) {
        deleteAllRecipes()
        addAllRecipes(recipes)
    }

}

