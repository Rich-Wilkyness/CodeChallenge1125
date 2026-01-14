package com.tc.recipes.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// TODO: are any of these values nullable?
@Entity(tableName = "recipe_table")
data class RecipeEntity(
    // no need to autogenerate this id as it will use the id from the api
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "cuisine")
    val cuisine: String,
    // we can ignore equals/hashCode
    // we won't be comparing the object as a whole, just use the id
    // entity1.id == entity2.id
    // might use a timestamp if we ever need to update old information
    @ColumnInfo(name = "image")
    val image: ByteArray
)

/*
Store recipe title + cuisine + image in Room
- store image in Room db as ByteArray?
 */