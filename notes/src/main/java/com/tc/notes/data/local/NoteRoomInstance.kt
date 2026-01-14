package com.tc.notes.data.local

import android.content.Context
import androidx.room.Room

object NoteRoomInstance {
    @Volatile
    private var INSTANCE: NoteDB? = null

    fun initializeDatabase(context: Context): NoteDB {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                NoteDB::class.java,
                "notes_database"
            ).build()

            INSTANCE = instance
            return instance
        }
    }
}