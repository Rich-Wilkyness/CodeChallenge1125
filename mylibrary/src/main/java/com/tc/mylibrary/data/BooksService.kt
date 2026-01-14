package com.tc.mylibrary.data

import retrofit2.http.GET

interface BooksService {

    @GET("books/")
    suspend fun getAllBooks(): List<BookDto>
}