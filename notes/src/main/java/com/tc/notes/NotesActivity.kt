package com.tc.notes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tc.notes.ui.NotesViewModel

class NotesActivity : AppCompatActivity() {

    private lateinit var viewModel: NotesViewModel

    // this is a recyclerView?
    private lateinit var adapter: NotesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notes)

        viewModel = NotesViewModel()

        viewModel.notesLiveData.observe(this) { notes ->
            adapter.submitList(notes)
        }

        viewModel.fetchNotes()
    }
}
