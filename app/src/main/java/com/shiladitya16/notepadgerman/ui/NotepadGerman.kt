package com.shiladitya16.notepadgerman.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.shiladitya16.notepadgerman.data.VocabRepository
import com.shiladitya16.notepadgerman.ui.screens.CourseScreen
import com.shiladitya16.notepadgerman.ui.screens.HomeScreen
import com.shiladitya16.notepadgerman.ui.screens.VocabularyScreen
import com.shiladitya16.notepadgerman.ui.screens.PhraseScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotepadGerman(){
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val currentTitle = bottomDestinations.find { it.route == currentRoute }?.label ?: ""

    val context = LocalContext.current
    val vocabRepository = remember { VocabRepository(context) }


    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text(currentTitle) })
        },
        bottomBar = {
            NavigationBar {
                bottomDestinations.forEach { dest ->
                    NavigationBarItem(
                        selected = currentRoute ==dest.route,
                        onClick = {
                            navController.navigate(dest.route) {
                                popUpTo(navController.graph.findStartDestination().id){
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(dest.icon, contentDescription = dest.label) },
                        label= { Text(dest.label)}
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destination.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Destination.Home.route) {HomeScreen()}
//            composable(Destination.Vocab.route) {VocabularyScreen(repository = vocabRepository,onWordClick = { id -> navController.navigate(vocabDetailRoute(id))})}
            composable(Destination.Vocab.route) { VocabularyScreen(repository = vocabRepository) }
            composable(Destination.Phrase.route) {PhraseScreen()}
            composable(Destination.Course.route) { CourseScreen()}
        }

    }
}