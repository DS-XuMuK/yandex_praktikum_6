package ru.yandexpraktikum.notekeeper.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ru.yandexpraktikum.add_note.presentation.AddNoteScreen
import ru.yandexpraktikum.add_note.presentation.AddNoteViewModel
import ru.yandexpraktikum.all_notes.presentation.AllNotesScreen
import ru.yandexpraktikum.all_notes.presentation.AllNotesViewModel
import ru.yandexpraktikum.notekeeper.di.ApplicationComponent

@Composable
fun NoteKeeperNavHost(
    applicationComponent: ApplicationComponent,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.AllNotes.route
    ) {
        composable(route = Screen.AllNotes.route) {
            var allNotesSubcomponent by remember { mutableStateOf<Any?>(null) }
            DisposableEffect(Unit) {
                allNotesSubcomponent = applicationComponent.allNotesSubcomponent().create()
                onDispose {
                    allNotesSubcomponent = null
                }
            }
            val viewModel: AllNotesViewModel = viewModel(
                factory = applicationComponent.allNotesSubcomponent().create().allNotesViewModelFactory()
            )
            AllNotesScreen(
                viewModel = viewModel,
                onAddNoteClick = {
                    navController.navigate(Screen.AddNote.route)
                }
            )
        }
        composable(route = Screen.AddNote.route) {
            var addNoteSubcomponent by remember { mutableStateOf<Any?>(null) }
            DisposableEffect(Unit) {
                addNoteSubcomponent = applicationComponent.addNoteSubcomponent().create()
                onDispose {
                    addNoteSubcomponent = null
                }
            }
            val viewModel: AddNoteViewModel = viewModel(
                factory = applicationComponent.addNoteSubcomponent().create().addNoteViewModelFactory()
            )
            AddNoteScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}