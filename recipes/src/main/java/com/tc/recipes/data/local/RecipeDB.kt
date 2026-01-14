package com.tc.recipes.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [RecipeEntity::class], version = 1, exportSchema = false)
abstract class RecipeDB: RoomDatabase() {
    abstract fun recipeDao(): RecipeDao
}