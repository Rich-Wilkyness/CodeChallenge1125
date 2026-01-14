package com.tc.users.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.tc.users.domain.Post
import com.tc.users.domain.User
import com.tc.users.domain.UserRepository
import com.tc.users.domain.usecase.GetPostsPagingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow


sealed class UserUiState() {
    object Loading: UserUiState()
    data class Success(
        val users: List<User>
    ): UserUiState()
    data class Error(
        val message: String? = ""
    ): UserUiState()
}


sealed class PostListUiState() {
    object Loading: PostListUiState()
    data class Success(
        val posts: List<Post>,
    ): PostListUiState()
    data class Error(
        val message: String? = "Unknown error message"
    ): PostListUiState()
}

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val getPostsPagingUseCase: GetPostsPagingUseCase
): ViewModel() {

    private val _userUiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val userUiState: StateFlow<UserUiState> = _userUiState


    private val _postListUiState = MutableStateFlow<PostListUiState>(PostListUiState.Loading)
    val postListUiState: StateFlow<PostListUiState> = _postListUiState

    val postsFlow: Flow<PagingData<Post>> = getPostsPagingUseCase.fetch10PostsPaging()
        .cachedIn(viewModelScope)

    init {
//        loadUsers()
    }

    // remember to use .update instead of .value - WHY?
    fun loadUsers() {
        _userUiState.value = UserUiState.Loading
        viewModelScope.launch {
            try {
                val result = userRepository.getAllUsers()
                _userUiState.update { UserUiState.Success(result) }
            } catch (e: Exception) {
                _userUiState.update { UserUiState.Error(e.message ?: "Unknown Error") }
            }
        }
    }

    fun loadPosts() {
        _postListUiState.value = PostListUiState.Loading
        viewModelScope.launch {
            try {
                val result = userRepository.getAllPosts()
                _postListUiState.update { PostListUiState.Success(result) }
            } catch(e: Exception) {
                _postListUiState.update { PostListUiState.Error(e.message ?: "Unknown Error") }
            }
        }
    }
}