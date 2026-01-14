package com.tc.users.data.model

import com.google.gson.annotations.SerializedName

data class PostModel(
    @SerializedName("userId")
    val userId: Int?,
    @SerializedName("id")
    val id: Int?,
    @SerializedName("title")
    val title: String?,
    @SerializedName("body")
    val body: String?
)


/*
Build an Android screen that fetches data from a public API, parses the response, and displays it in a list. The screen must correctly handle loading, success, and error states.
https://jsonplaceholder.typicode.com/posts
[
  {
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati",
    "body": "quia et suscipit..."
  }
]
 */