package com.shiladitya16.notepadgerman.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shiladitya16.notepadgerman.data.CourseItem
import com.shiladitya16.notepadgerman.data.CourseRepository

@Composable
fun CourseNotesScreen(
    repository: CourseRepository,
    courseId: String,
    onNoteClick: (String) -> Unit = {}
) {
    val item by produceState<CourseItem?>(null, repository, courseId) {
        value = repository.getCourse(courseId)
    }
    val loaded = item
    if (loaded == null) {
        LoadingBox()
    } else {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = loaded.course.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(loaded.course.notes, key = { it.id }) { note ->
                    CourseListRow(title = note.title, onClick = { onNoteClick(note.id) })
                }
            }
        }
    }
}