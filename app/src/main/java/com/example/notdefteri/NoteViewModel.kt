package com.example.notdefteri

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class NoteViewModel : ViewModel() {
    val notes = mutableStateListOf<Note>()
    private var nextId = 1

    fun add(title: String, content: String) {
        if (title.isBlank() && content.isBlank()) return
        notes.add(0, Note(nextId++, title.trim(), content.trim()))
    }

    fun delete(note: Note) {
        notes.remove(note)
    }
}