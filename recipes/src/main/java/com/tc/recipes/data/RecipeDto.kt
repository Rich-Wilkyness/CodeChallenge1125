package com.tc.recipes.data

import com.google.gson.annotations.SerializedName

data class RecipeDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("ingredients")
    val ingredients: List<String>,
    @SerializedName("instructions")
    val instructions: List<String>,
    @SerializedName("prepTimeMinutes")
    val prepTimeMinutes: Int,
    @SerializedName("cookTimeMinutes")
    val cookTimeMinutes: Int,
    @SerializedName("servings")
    val servings: Int,
    @SerializedName("difficulty")
    val difficulty: String,
    @SerializedName("cuisine")
    val cuisine: String,
    @SerializedName("caloriesPerServing")
    val caloriesPerServing: Int,
    @SerializedName("tags")
    val tags: List<String>,
    @SerializedName("userId")
    val userId: Int,
    @SerializedName("image")
    val image: String,
    @SerializedName("rating")
    val rating: Float,
    @SerializedName("reviewCount")
    val reviewCount: Int,
    @SerializedName("mealType")
    val mealType: List<String>
)