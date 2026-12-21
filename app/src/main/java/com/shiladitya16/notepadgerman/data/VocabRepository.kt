package com.shiladitya16.notepadgerman.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class VocabRepository(context: Context) {
    private val appContext = context.applicationContext
    private val json = Json { ignoreUnknownKeys = true }
    @Volatile
    private var cache: List<VocabWord>? = null

    suspend fun getAllWords(): List<VocabWord> = withContext(Dispatchers.IO) {
        cache ?: load().also { cache = it }
    }

    suspend fun getWord(id: Int): VocabWord? = getAllWords().find { it.id == id }

    private fun load(): List<VocabWord> {
        val text = appContext.assets.open("vocab.json")
            .bufferedReader()
            .use { it.readText() }
        return json.decodeFromString<VocabFile>(text).list
    }
}