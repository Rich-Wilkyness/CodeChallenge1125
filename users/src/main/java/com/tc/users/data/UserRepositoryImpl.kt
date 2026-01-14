package com.tc.users.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.tc.users.data.local.post.PostDao
import com.tc.users.data.mappers.toListOfPost
import com.tc.users.data.mappers.toPost
import com.tc.users.data.mappers.toUser
import com.tc.users.data.paging.PostsPagingSource
import com.tc.users.data.remote.UserService
import com.tc.users.domain.Post
import com.tc.users.domain.User
import com.tc.users.domain.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

// TODO is it necessary to inject here?
class UserRepositoryImpl @Inject constructor(
    private val userService: UserService,
    private val postDao: PostDao
    // TODO: add Dao
): UserRepository {
    override suspend fun getAllUsers(): List<User> {
        return userService.getAllUsers().map { it.toUser() }
    }

    override suspend fun getAllPosts(): List<Post> {
        return userService.getAllPosts().toListOfPost()
    }

    override fun getAllPostsPageFlow(
        pageSize: Int,
        enablePlaceHolders: Boolean,
        prefetchDistance: Int,
        initialLoadSize: Int,
        maxCacheSize: Int
    ): Flow<PagingData<Post>> {
        return Pager(
            config = PagingConfig(
                pageSize = pageSize,
                enablePlaceholders = enablePlaceHolders,
                prefetchDistance = prefetchDistance,
                initialLoadSize = initialLoadSize,
                maxSize = maxCacheSize
            ), pagingSourceFactory = {
                PostsPagingSource(userService)
            }
        ).flow.map { pagingData ->
            // since it's a flow we map 1 post at a time, not the list
            pagingData.map { it.toPost() }
        }
    }

    override suspend fun postDao(): List<Post> {
        TODO("Not yet implemented")
    }
}