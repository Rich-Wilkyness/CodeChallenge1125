package com.tc.mylibrary.data

import com.google.gson.annotations.SerializedName

data class BookDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("author")
    val author: String,
    @SerializedName("price")
    val price: Int,
    @SerializedName("rating")
    val rating: Float,

    // coverImage here?
    val coverImage: String?
)

data class Book(
    val book: BookDto,
    val coverImage: String?
)