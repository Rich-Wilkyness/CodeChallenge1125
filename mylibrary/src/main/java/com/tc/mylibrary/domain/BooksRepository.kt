package com.tc.mylibrary.domain

import com.tc.mylibrary.data.BookDto

interface BooksRepository {

    suspend fun getAllBooks(): List<BookDto>
}