package com.tc.notes.ui

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.tc.notes.data.Note
import com.tc.notes.data.NotesRepository

class NotesViewModel : ViewModel() {

    val notesLiveData = MutableLiveData<List<Note>>()

    fun fetchNotes() {
        Thread {
            val notes = NotesRepository().getNotesFromDB()
            notesLiveData.value = notes
        }.start()
    }
}
