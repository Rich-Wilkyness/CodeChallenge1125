package com.tc.users.data.local.post

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow


// NOTE: will probably set up a WorkManager to sync API data
// TODO: need to determine sync pattern for updating local cache -> Look at Notes/Local_Cache/Caching_Strategies.md

@Dao
interface PostDao {
    // functions that return a Flow cannot be suspended
    // Flow is already asynchronous
    // since this is already a flow, we can use paging 3 very easily
    // TODO: can setup the paging indexes here for better performance?
    @Query("SELECT * FROM post_table")
    fun getAllPostsFlow(): Flow<List<PostEntity>>


    @Insert
    suspend fun addAllPosts(posts: List<PostEntity>)

    // TODO: determine caching strategy before adding more
}

/*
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
 */