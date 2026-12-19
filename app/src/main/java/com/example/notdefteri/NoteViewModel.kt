package com.example.notdefteri

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class NoteViewModel : ViewModel() {
    val notes = mutableStateListOf<Note>()
    private var nextId = 1

    fun find(id: Int): Note? = notes.firstOrNull { it.id == id }

    fun save(id: Int, title: String, content: String, color: Int) {
        if (title.isBlank() && content.isBlank()) return
        if (id == 0) {
            notes.add(0, Note(nextId++, title.trim(), content.trim(), color))
        } else {
            val index = notes.indexOfFirst { it.id == id }
            if (index >= 0) {
                notes[index] = notes[index].copy(
                    title = title.trim(),
                    content = content.trim(),
                    color = color
                )
            }
        }
    }

    fun delete(note: Note) {
        notes.remove(note)
    }
}