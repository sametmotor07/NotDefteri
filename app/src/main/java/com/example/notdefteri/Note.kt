package com.example.notdefteri

import androidx.compose.ui.graphics.Color

data class Note(
    val id: Int,
    val title: String,
    val content: String,
    val color: Int = 0,
    val pinned: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

val noteColors = listOf(
    Color(0xFFFFF59D),
    Color(0xFFA5D6A7),
    Color(0xFF90CAF9),
    Color(0xFFF48FB1),
    Color(0xFFFFCC80)
)