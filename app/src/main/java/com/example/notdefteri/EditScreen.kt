package com.example.notdefteri

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(viewModel: NoteViewModel, noteId: Int, onDone: () -> Unit) {
    val existing = remember(noteId) { viewModel.find(noteId) }
    var title by remember(noteId) { mutableStateOf(existing?.title ?: "") }
    var content by remember(noteId) { mutableStateOf(existing?.content ?: "") }
    var color by remember(noteId) { mutableIntStateOf(existing?.color ?: 0) }

    BackHandler { onDone() }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (noteId == 0) "Yeni Not" else "Notu Düzenle") },
                navigationIcon = { TextButton(onClick = onDone) { Text("Geri") } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Başlık") },
                singleLine = true
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                label = { Text("Not") }
            )
            Spacer(Modifier.height(16.dp))
            Text("Renk")
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                noteColors.forEachIndexed { index, c ->
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(c)
                            .border(
                                if (index == color) 3.dp else 1.dp,
                                if (index == color) Color.Black else Color.Gray,
                                CircleShape
                            )
                            .clickable { color = index }
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    viewModel.save(noteId, title, content, color)
                    onDone()
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Kaydet")
            }
        }
    }
}