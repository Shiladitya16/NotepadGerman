package com.shiladitya16.notepadgerman.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Destination(val route: String, val label: String, val icon: ImageVector) {
    object Home : Destination("home", "Home", Icons.Filled.Home)
    object Vocab : Destination("vocab", "Vocab", Icons.Filled.Menu)
    object Phrase : Destination("phrase", "Phrase", Icons.Filled.Edit)
//    object Game : Destination("game", "Game", Icons.Filled.PlayArrow)

    object Course : Destination("course", "Course", Icons.Filled.Book)
}

val bottomDestinations = listOf(
    Destination.Home,
    Destination.Vocab,
    Destination.Phrase,
//    Destination.Game,
    Destination.Course
)