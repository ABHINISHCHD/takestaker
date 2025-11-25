package com.example.notestaker.ui.theme.screen.Favorite

import android.app.Application
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.notestaker.Routes
import com.example.notestaker.ui.theme.screen.Notes.NoteItem
import com.example.notestaker.ui.theme.screen.Notes.NotesViewModel

@Composable
fun FavoriteScreen(
    navController: NavController,
    notesViewModel: NotesViewModel = viewModel(
    factory = ViewModelProvider.AndroidViewModelFactory.getInstance(
        LocalContext.current.applicationContext as Application
    )
)) {
    val notes by notesViewModel.favNotes.collectAsState(initial = emptyList())

    LazyColumn(
        modifier = Modifier.padding(8.dp)
    ) {
        items(notes){note ->
            NoteItem(note = note, {
                navController.navigate(Routes.AddNote.buildPath(note.id))
            },{
                notesViewModel.deleteNote(note)
            })
        }
    }
}