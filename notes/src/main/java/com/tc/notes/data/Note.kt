package com.tc.notes.data

import com.google.gson.annotations.SerializedName

data class Note(
    @SerializedName("id")
    val id: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("details")
    val detail: String
)
