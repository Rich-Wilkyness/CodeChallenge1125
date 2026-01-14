package com.tc.users.data.remote

import com.tc.users.data.model.PostModel
import com.tc.users.data.model.UserModel
import retrofit2.http.GET

interface UserService {

    @GET("users")
    suspend fun getAllUsers(): List<UserModel>

    @GET("posts")
    suspend fun getAllPosts(): List<PostModel>
}

