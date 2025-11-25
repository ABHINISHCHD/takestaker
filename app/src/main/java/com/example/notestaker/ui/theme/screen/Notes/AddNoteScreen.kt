package com.example.notestaker.ui.theme.screen.Notes

import android.app.Application
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.notestaker.Data.Note
import org.w3c.dom.Text

@Composable
fun AddNoteScreen(
    navController: NavController,
    noteId: Int?,
    notesViewModel: NotesViewModel = viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory.getInstance(
            LocalContext.current.applicationContext as Application
        )
    )
){
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isFav by remember { mutableStateOf(false) }
    var uid by remember { mutableStateOf("") }
    LaunchedEffect(key1 = Unit) {
        if (noteId != null) {
            val existingNote = notesViewModel.getNoteById(noteId)
            Log.d("exexexexexexexexexexex", "existingNote: ${existingNote}")
            if(existingNote != null){
                title = existingNote.title
                description = existingNote.content
                isFav = existingNote.isFavorite
                uid = existingNote.uid
            }
        }
    }

        Column(
            modifier = Modifier.fillMaxSize().padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if(isFav) Icons.Filled.Star else Icons.Outlined.Star,
                    contentDescription = "Fav",
                    modifier = Modifier.padding(end = 8.dp)
                        .clickable{isFav = !isFav},
                    tint = if(isFav) Color(0XFFFFC107) else Color.Gray
                )
            }


            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = title,
                onValueChange = { title = it },
                placeholder = { Text("Title") }, // The placeholder should be a Text composable
                shape = RoundedCornerShape(8.dp),

            )
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                modifier = Modifier.fillMaxWidth()
                    .height(150.dp),
                value = description,
                onValueChange = { description = it },
                placeholder = { Text("Description") },
                shape = RoundedCornerShape(8.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    print("jjlksdjfldjfkjdslk")
                    if(title.isNotBlank()){
                        Log.d("AddNoteScreen", "print tnot id ${noteId}")
                        if (noteId == null) {
                            notesViewModel.saveNote(title, description, isFav)
                            navController.navigateUp()
                        }else{
                            val updatedNote = Note(id = noteId, title = title, content = description, isFavorite = isFav, uid = uid)
                            Log.d("AddNoteScreen", "elsebock${updatedNote}")

                            notesViewModel.updateNote(updatedNote)
                        }
                        navController.navigateUp()
                    }
                }
            ) {
                Text("Save")
            }
        }

}