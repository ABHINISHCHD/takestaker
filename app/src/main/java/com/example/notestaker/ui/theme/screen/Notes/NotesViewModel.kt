package com.example.notestaker.ui.theme.screen.Notes

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.notestaker.Data.Note
import com.example.notestaker.Data.NotesRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class NotesViewModel(application: Application): AndroidViewModel(application){
    private val repository: NotesRepository = NotesRepository(application)
    private  val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    val allNotes: Flow<List<Note>> = repository.allNotes

    val favNotes: Flow<List<Note>> = repository.getFavNotes()

    suspend fun getNoteById(noteId: Int): Note? {
        return repository.getNoteById(noteId)
    }
    fun saveNote(title: String, description: String, isFav: Boolean){
        viewModelScope.launch {
            withContext(NonCancellable){
                var firestoreId = ""
                val userId = auth.currentUser?.uid
                if(!userId.isNullOrEmpty()){
                    try {
                        firestoreId = saveNotes(userId,title,description, isFav)
                    }catch (e: Exception){
                        Log.e("NotesViewModel", "Error saving note", e)
                    }
                }
                val note = Note(title = title, content = description, isFavorite = isFav, uid = firestoreId)
                repository.insert(note)
            }
        }
    }
    // Add this function to handle updates
    fun updateNote(note: Note) {
        // Use NonCancellable to prevent the save from stopping if the user leaves the screen
        viewModelScope.launch {
            withContext(NonCancellable) {
                try {
                    // 1. Update local Room database
                    repository.update(note)

                    // 2. Update Firestore (if user is logged in)
                    val userId = auth.currentUser?.uid
                    if (!userId.isNullOrEmpty()) {
                        Log.d("NotesViewModel", "Updating Firestore for uid: ${note.uid}")

                        val notesCollection = firestore.collection("users")
                            .document(userId)
                            .collection("notes")

                        val querySnapshot = notesCollection
                            .whereEqualTo("uid", note.uid)
                            .get()
                            .await()

                        for (document in querySnapshot.documents) {
                            notesCollection.document(document.id).update(
                                mapOf(
                                    "title" to note.title,
                                    "content" to note.content,
                                    "isFavorite" to note.isFavorite
                                )
                            ).await()
                        }
                        Log.d("NotesViewModel", "Firestore update success")
                    }
                } catch (e: Exception) {
                    Log.e("NotesViewModel", "Error updating note", e)
                }
            }
        }
    }

    fun deleteNote(note:Note){
        viewModelScope.launch {
            repository.deletebyId(note.uid)

            val userId = auth.currentUser?.uid
            if(!userId.isNullOrEmpty()){
                try {
                    firestore.collection("users")
                        .document(userId)
                        .collection("notes").document(note.uid).delete().await()

                }catch (e: Exception){
                    Log.e("NotesViewModel", "Error deleting note${e}")
                }

            }
        }
    }

    private suspend fun saveNotes(uInt: String,title: String, content: String,isFav: Boolean): String {
        val note = hashMapOf(
            "title" to title,
            "content" to content,
            "isFavorite" to isFav
        )

        val ref = firestore.collection("users").document(uInt).collection("notes").add(note).await()
        Log.d("====refecne", "saveNotes: ${ref.id}")
        ref.update("uid",ref.id).await()

        return ref.id
    }
}
