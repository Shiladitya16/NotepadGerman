package com.shiladitya16.notepadgerman.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.IconButton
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.shiladitya16.notepadgerman.data.VocabRepository
import com.shiladitya16.notepadgerman.data.CourseRepository
import com.shiladitya16.notepadgerman.ui.screens.CourseNotesScreen
import com.shiladitya16.notepadgerman.ui.screens.CourseScreen
import com.shiladitya16.notepadgerman.ui.screens.HomeScreen
import com.shiladitya16.notepadgerman.ui.screens.NoteScreen
import com.shiladitya16.notepadgerman.ui.screens.VocabularyScreen
import com.shiladitya16.notepadgerman.ui.screens.PhraseScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotepadGerman(){
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val selectedTab: Destination? = when (currentRoute) {
        COURSE_NOTES_ROUTE, COURSE_NOTE_ROUTE -> Destination.Course
        else -> bottomDestinations.find { it.route == currentRoute }
    }
    val isSubScreen = currentRoute == COURSE_NOTES_ROUTE || currentRoute == COURSE_NOTE_ROUTE
    val currentTitle = selectedTab?.label ?: ""

    val context = LocalContext.current
    val vocabRepository = remember { VocabRepository(context) }
    val courseRepository = remember { CourseRepository(context) }


    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(currentTitle) },
                navigationIcon = {
                    if (isSubScreen) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                bottomDestinations.forEach { dest ->
                    NavigationBarItem(
                        selected = dest == selectedTab,
                        onClick = {
                            if (isSubScreen && dest == selectedTab) {
                                // Tapping the tab you are in goes back to its first screen
                                navController.popBackStack(dest.route, inclusive = false)
                            } else {
                                navController.navigate(dest.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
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
            composable(Destination.Course.route) {
                CourseScreen(
                    repository = courseRepository,
                    onCourseClick = { id -> navController.navigate(courseNotesRoute(id)) }
                )
            }
            composable(
                route = COURSE_NOTES_ROUTE,
                arguments = listOf(navArgument("courseId") { type = NavType.StringType })
            ) { entry ->
                val courseId = entry.arguments?.getString("courseId").orEmpty()
                CourseNotesScreen(
                    repository = courseRepository,
                    courseId = courseId,
                    onNoteClick = { noteId ->
                        navController.navigate(courseNoteRoute(courseId, noteId))
                    }
                )
            }
            composable(
                route = COURSE_NOTE_ROUTE,
                arguments = listOf(
                    navArgument("courseId") { type = NavType.StringType },
                    navArgument("noteId") { type = NavType.StringType }
                )
            ) { entry ->
                NoteScreen(
                    repository = courseRepository,
                    courseId = entry.arguments?.getString("courseId").orEmpty(),
                    noteId = entry.arguments?.getString("noteId").orEmpty()
                )
            }
        }
    }
}