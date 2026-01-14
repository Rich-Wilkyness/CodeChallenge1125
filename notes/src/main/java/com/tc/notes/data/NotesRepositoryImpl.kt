package com.tc.notes.data

import android.content.Context
import com.tc.notes.data.local.NoteDao
import com.tc.notes.data.local.NoteRoomInstance

class NotesRepository(
    private val noteDao: NoteDao
) {

    fun getNotesFromDB(): List<Note> {
//        return AppDatabase.getInstance().noteDao().getAllNotes()
        // TODO: don't initialize the database in the Repository, initialize it in the app
        // TODO: pass in the noteDao for constructor injection
        return noteDao.getAllNotes()
    }
}
