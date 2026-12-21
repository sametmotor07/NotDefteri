package com.example.notdefteri

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import org.json.JSONArray
import org.json.JSONObject

class NoteViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("notes", Context.MODE_PRIVATE)
    private val all = mutableStateListOf<Note>()
    private var nextId = 1

    var query by mutableStateOf("")

    val visible: List<Note>
        get() {
            val q = query.trim()
            val filtered = if (q.isEmpty()) all.toList() else all.filter {
                it.title.contains(q, ignoreCase = true) || it.content.contains(q, ignoreCase = true)
            }
            return filtered.sortedWith(
                compareByDescending<Note> { it.pinned }.thenByDescending { it.createdAt }
            )
        }

    init {
        load()
    }

    fun find(id: Int): Note? = all.firstOrNull { it.id == id }

    fun save(id: Int, title: String, content: String, color: Int) {
        if (title.isBlank() && content.isBlank()) return
        if (id == 0) {
            all.add(Note(nextId++, title.trim(), content.trim(), color))
        } else {
            val index = all.indexOfFirst { it.id == id }
            if (index >= 0) {
                all[index] = all[index].copy(
                    title = title.trim(),
                    content = content.trim(),
                    color = color
                )
            }
        }
        persist()
    }

    fun togglePin(note: Note) {
        val index = all.indexOfFirst { it.id == note.id }
        if (index >= 0) {
            all[index] = all[index].copy(pinned = !all[index].pinned)
            persist()
        }
    }

    fun delete(note: Note) {
        all.removeAll { it.id == note.id }
        persist()
    }

    private fun persist() {
        val arr = JSONArray()
        all.forEach {
            arr.put(
                JSONObject()
                    .put("id", it.id)
                    .put("title", it.title)
                    .put("content", it.content)
                    .put("color", it.color)
                    .put("pinned", it.pinned)
                    .put("createdAt", it.createdAt)
            )
        }
        prefs.edit().putString("data", arr.toString()).apply()
    }

    private fun load() {
        val raw = prefs.getString("data", null) ?: return
        try {
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                all.add(
                    Note(
                        id = o.getInt("id"),
                        title = o.getString("title"),
                        content = o.getString("content"),
                        color = o.getInt("color"),
                        pinned = o.getBoolean("pinned"),
                        createdAt = o.getLong("createdAt")
                    )
                )
            }
            nextId = (all.maxOfOrNull { it.id } ?: 0) + 1
        } catch (e: Exception) {
            all.clear()
        }
    }
}