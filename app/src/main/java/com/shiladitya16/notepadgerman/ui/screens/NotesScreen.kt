package com.shiladitya16.notepadgerman.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shiladitya16.notepadgerman.data.ClassNote
import com.shiladitya16.notepadgerman.data.CourseRepository

@Composable
fun NoteScreen(
    repository: CourseRepository,
    courseId: String,
    noteId: String
){
    val note by produceState<ClassNote?>(null, repository, courseId, noteId) {
        value = repository.getNote(courseId, noteId)
    }
    val loaded = note
    if (loaded == null) {
        LoadingBox()
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = loaded.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            SelectionContainer {
                Text(
                    text = loaded.contents.joinToString("\n"),
                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 26.sp)
                )
            }
        }
    }
}