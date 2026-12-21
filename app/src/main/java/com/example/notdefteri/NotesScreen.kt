package com.example.notdefteri

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(
    viewModel: NoteViewModel,
    onAdd: () -> Unit,
    onEdit: (Int) -> Unit
) {
    var toDelete by remember { mutableStateOf<Note?>(null) }
    val notes = viewModel.visible
    val formatter = remember { SimpleDateFormat("d MMM yyyy", Locale("tr")) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { CenterAlignedTopAppBar(title = { Text("Not Defteri", fontWeight = FontWeight.Bold) }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) { Text("+", style = MaterialTheme.typography.headlineSmall) }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            OutlinedTextField(
                value = viewModel.query,
                onValueChange = { viewModel.query = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Notlarda ara") },
                singleLine = true,
                shape = RoundedCornerShape(24.dp)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "${notes.size} not",
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(Modifier.height(8.dp))

            if (notes.isEmpty()) {
                Text(
                    if (viewModel.query.isBlank()) "Henüz not yok. + ile ekle." else "Sonuç bulunamadı."
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(notes, key = { it.id }) { note ->
                        val cardColor = noteColors[note.color.coerceIn(0, noteColors.lastIndex)]
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onEdit(note.id) },
                            shape = RoundedCornerShape(16.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = cardColor,
                                contentColor = Color.Black
                            )
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    (if (note.pinned) "📌 " else "") + note.title.ifEmpty { "(Başlıksız)" },
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                if (note.content.isNotEmpty()) {
                                    Spacer(Modifier.height(4.dp))
                                    Text(note.content, maxLines = 3)
                                }
                                Spacer(Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        formatter.format(Date(note.createdAt)),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                    Row {
                                        TextButton(onClick = { viewModel.togglePin(note) }) {
                                            Text(if (note.pinned) "Sabiti kaldır" else "Sabitle", color = Color.Black)
                                        }
                                        TextButton(onClick = { toDelete = note }) {
                                            Text("Sil", color = Color.Black)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    toDelete?.let { note ->
        AlertDialog(
            onDismissRequest = { toDelete = null },
            title = { Text("Notu sil") },
            text = { Text("Bu not kalıcı olarak silinecek.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.delete(note)
                    toDelete = null
                }) { Text("Sil") }
            },
            dismissButton = {
                TextButton(onClick = { toDelete = null }) { Text("Vazgeç") }
            }
        )
    }
}