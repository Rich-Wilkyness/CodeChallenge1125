package com.tc.recipes.data.local

import android.content.Context
import androidx.room.Room

object DBInstance {

//    @Volatile
//    private var INSTANCE: TodoDatabase? = null
//
//    // this method is safer than one show by Adam
//    // Thread-safe singleton: @Volatile + synchronized ensures only one DB instance is created under concurrent access.
//    // Uses context.applicationContext so you won’t leak an Activity or Service.
//    // Proper lazy initialization and clear lifecycle ownership.
//    // queue's new tasks
//    fun initializeDatabase(context: Context): TodoDatabase {
//        return com.example.roomdatabase.data.local.DBInstance.INSTANCE ?: synchronized(this) {
//            val instance = Room.databaseBuilder(
//                context.applicationContext,
//                TodoDatabase::class.java,
//                "todo_database"
//            ).build()
//
//            com.example.roomdatabase.data.local.DBInstance.INSTANCE = instance
//            return instance
//        }
//    }

    @Volatile
    private var INSTANCE: RecipeDB? = null

    fun initializeDatabase(context: Context): RecipeDB {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                RecipeDB::class.java,
                "recipe_database"
            ).build()

            INSTANCE = instance
            return instance
        }
    }
}