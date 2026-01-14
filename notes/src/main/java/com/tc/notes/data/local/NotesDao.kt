package com.tc.notes.data.local

import androidx.room.Dao
import androidx.room.Query
import com.tc.notes.data.Note

@Dao
interface NoteDao {

    @Query("SELECT * FROM note")
    fun getAllNotes(): List<Note> // TODO: do i need to make this List<NoteEntity>?

    // notice this is not suspended, using Thread not a coroutine (view model)
    // this would be an old way of doing things before Room supported coroutines
}
