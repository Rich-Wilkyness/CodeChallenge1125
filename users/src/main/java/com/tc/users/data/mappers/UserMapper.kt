package com.tc.users.data.mappers

import com.tc.users.data.model.UserModel
import com.tc.users.domain.User


fun UserModel.toUser(): User {
     return User(
        id = id ?: 0, // not sure what to do if id is unknown -> needs to be unique...
        name = name ?: "Unknown",
        email = email ?: "Unknown",
        city = address?.city ?: "Unknown"
    )
}


fun List<UserModel>.toUsers(): List<User> {
    return this.map { it.toUser() }
}