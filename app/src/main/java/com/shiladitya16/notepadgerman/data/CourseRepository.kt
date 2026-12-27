package com.shiladitya16.notepadgerman.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class CourseRepository(context: Context) {
    private val appContext = context.applicationContext
    private val json = Json { ignoreUnknownKeys = true }
    @Volatile
    private var cache: List<CourseItem>? = null
    suspend fun getCourses(): List<CourseItem> = withContext(Dispatchers.IO) {
        cache ?: load().also { cache = it }
    }
    suspend fun getCourse(courseId: String): CourseItem? =
        getCourses().find { it.id == courseId }

    suspend fun getNote(courseId: String, noteId: String): ClassNote? =
        getCourse(courseId)?.course?.notes?.find { it.id == noteId }

    private fun load(): List<CourseItem> {
        val files = appContext.assets.list("courses")
            .orEmpty()
            .filter { it.endsWith(".json") }
            .sorted()

        return files.map { fileName ->
            val text = appContext.assets.open("courses/$fileName")
                .bufferedReader()
                .use { it.readText() }
            val course = json.decodeFromString<Course>(text)
            val duplicates = course.notes.groupBy { it.id }.filterValues { it.size > 1 }.keys
            require(duplicates.isEmpty()) {
                "$fileName has duplicate note ids: ${duplicates.joinToString()}"
            }
            CourseItem(id = fileName.removeSuffix(".json"), course = course)
        }
    }
}