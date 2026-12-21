package com.shiladitya16.notepadgerman.data

import kotlinx.serialization.Serializable

@Serializable
data class VocabFile(
    val title: String = "",
    val list: List<VocabWord>
)
@Serializable
data class VocabWord(
    val id: Int,
    val word: String,
    val level: String,
    val frequency: String = "",
    val type: String = "",
    val pronunciation: String = "",
    val meaning: String,

    val article: String? = null,
    val plural: String? = null,
)

val VocabWord.displayTitle: String
    get() = if (article.isNullOrBlank()) word else "$article $word"
