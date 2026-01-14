package com.tc.recipes.domain

data class Recipe(
    val id: String,
    val title: String,
    val cuisine: String,
    val image: ByteArray
)