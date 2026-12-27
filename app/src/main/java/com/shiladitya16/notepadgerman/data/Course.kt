package com.shiladitya16.notepadgerman.data

import kotlinx.serialization.Serializable

@Serializable
data class Course(
    val title: String,
    val notes: List<ClassNote>
)

@Serializable
data class ClassNote(
    val id: String,                           // unique inside its course
    val title: String,
    val contents: List<String> = emptyList()  // one entry per line; "" = blank line
)

data class CourseItem(
    val id: String,
    val course: Course
)