package com.tc.users.domain

data class Post(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)
