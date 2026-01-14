package com.tc.users.domain

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    suspend fun getAllUsers(): List<User>

    suspend fun getAllPosts(): List<Post>

    fun getAllPostsPageFlow(
        pageSize: Int,
        enablePlaceHolders: Boolean,
        prefetchDistance: Int,
        initialLoadSize: Int,
        maxCacheSize: Int
    ): Flow<PagingData<Post>>

    suspend fun postDao(): List<Post>
}