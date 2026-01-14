package com.tc.users.data.mappers

import com.tc.users.data.model.PostModel
import com.tc.users.domain.Post


fun PostModel.toPost(): Post {
    return Post(
        userId = userId ?: 0,
        id = id ?: 0,
        title = title ?: "Unknown",
        body = body ?: "Unknown"
    )
}

fun List<PostModel>.toListOfPost(): List<Post> {
    return this.map { it.toPost() }
}

// TODO: need a mapper from the API to the Room Entity