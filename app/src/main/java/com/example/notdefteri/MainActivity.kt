package com.example.notdefteri

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    private val viewModel: NoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                var editingId by rememberSaveable { mutableStateOf<Int?>(null) }
                val id = editingId
                if (id == null) {
                    NotesScreen(
                        viewModel = viewModel,
                        onAdd = { editingId = 0 },
                        onEdit = { editingId = it }
                    )
                } else {
                    EditScreen(
                        viewModel = viewModel,
                        noteId = id,
                        onDone = { editingId = null }
                    )
                }
            }
        }
    }
}