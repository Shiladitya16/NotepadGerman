package com.shiladitya16.notepadgerman.ui

const val COURSE_NOTES_ROUTE = "course/{courseId}"
const val COURSE_NOTE_ROUTE = "course/{courseId}/{noteId}"

fun courseNotesRoute(courseId: String) = "course/$courseId"
fun courseNoteRoute(courseId: String, noteId: String) = "course/$courseId/$noteId"