package com.tc.users.domain.usecase

import androidx.paging.PagingData
import com.tc.users.domain.Post
import com.tc.users.domain.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPostsPagingUseCase @Inject constructor(
    val userRepository: UserRepository
) {

    operator fun invoke(
        pageSize: Int = 20,
        enablePlaceHolders: Boolean = false,
        prefetchDistance: Int = 10,
        initialLoadSize: Int = 40,
        maxCacheSize: Int = 200
    ): Flow<PagingData<Post>> {
        return userRepository.getAllPostsPageFlow(
            pageSize = pageSize,
            enablePlaceHolders = enablePlaceHolders,
            prefetchDistance = prefetchDistance,
            initialLoadSize = initialLoadSize,
            maxCacheSize = maxCacheSize
        )
    }
    fun fetch10PostsPaging(): Flow<PagingData<Post>> {
        return invoke(pageSize = 10)
    }
}