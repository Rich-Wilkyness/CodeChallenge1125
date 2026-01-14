package com.tc.mylibrary.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tc.mylibrary.data.BookDto
import com.tc.mylibrary.data.BooksRetrofit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed class BookListUiState {
    data object Loading : BookListUiState()
    data class Success(val books: List<BookDto>) : BookListUiState()
    data class Error(val error: String) : BookListUiState()
}

class BooksViewModel : ViewModel() {

    private val booksApi = BooksRetrofit.BOOKS_API

    private val _bookListUiState = MutableStateFlow<BookListUiState>(BookListUiState.Loading)
    val bookListUiState: StateFlow<BookListUiState> = _bookListUiState

    init {
        loadBooks()
    }

    private fun loadBooks() {
        _bookListUiState.value = BookListUiState.Loading
        viewModelScope.launch {
            try {
                val result = booksApi.getAllBooks()
                _bookListUiState.update { BookListUiState.Success(result) }
            } catch (e: Exception) {
                _bookListUiState.update {
                    BookListUiState.Error(e.message ?: "Unknown error")
                }
            }
        }
    }
}