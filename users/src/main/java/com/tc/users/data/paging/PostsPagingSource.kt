package com.tc.users.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.tc.users.data.model.PostModel
import com.tc.users.data.remote.UserService

// note this can be wired to either the remote or local
// this is an example of remote network paging - not a great way to do it
class PostsPagingSource(
    private val userService: UserService
): PagingSource<Int, PostModel>() { // NOTE: PagingSource returns a list of items, no need to define this as a list here

    private val numOfOffScreenPage: Int = 4 //

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PostModel> {
        val pageIndex = params.key ?: 1
        val pageSize = params.loadSize
        return try {
            // optionally you can setup paging on the server side and pass that in here.
            val allPosts = userService.getAllPosts()

            val fromIndex = (pageIndex - 1) * pageSize
            if (fromIndex >= allPosts.size) {
                return LoadResult.Page(
                    data = emptyList(),
                    prevKey = if (pageIndex == 1) null else pageIndex - 1,
                    nextKey = null
                )
            }

            val toIndex = minOf(fromIndex + pageSize, allPosts.size)
            val pageData = allPosts.subList(fromIndex, toIndex)

            LoadResult.Page(
                data = pageData,
                prevKey = if (pageIndex == 1) null else pageIndex - 1,
                nextKey = if (toIndex >= allPosts.size) null else pageIndex + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, PostModel>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(numOfOffScreenPage)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(numOfOffScreenPage)
        }
    }
}
