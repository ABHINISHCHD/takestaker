package com.example.notestaker.ui.theme.screen.Authentication

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notestaker.Data.Note
import com.example.notestaker.Data.NotesRepository
import com.example.notestaker.Data.SessionRepository
import com.example.notestaker.Data.UserSession
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

sealed class LoginUiState {
    data object Idle : LoginUiState() // Default state
    data object Loading : LoginUiState() // When sign-in is in progress
    data class Success(val uid: String) : LoginUiState() // When sign-in is successful
    data class Error(val message: String) : LoginUiState() // When an error occurs
}

class LoginViewModel(application: Application) : AndroidViewModel(application){
    var loginUiState: LoginUiState by mutableStateOf(LoginUiState.Idle)
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    private val sessionRepository: SessionRepository = SessionRepository(application)

    private val notesRepository: NotesRepository = NotesRepository(application)
    fun SignIn(email: String, password: String){
        if(loginUiState == LoginUiState.Loading) return
        if(email.isBlank() || password.isBlank()){
            loginUiState = LoginUiState.Error("Email and password cannot be empty")
            return

        }
        loginUiState = LoginUiState.Loading
        viewModelScope.launch {
            try{
                val result = auth.signInWithEmailAndPassword(email,password).await()
                val user = result.user
                if(user != null){

                    val notesSnapshot = firestore.collection("users").document(user.uid).collection("notes").get().await()

                    val firestoreNotes = notesSnapshot.toObjects(Note::class.java)
                    notesRepository.syncNotes(firestoreNotes)
                    val userProfile = firestore.collection("users").document(user.uid).get().await()
                    val name = userProfile.getString("name") ?: "No Name"
                    val userEmail = userProfile.getString("email") ?: "No Email"
                    val session = UserSession(uid = user.uid, name = name, email = userEmail)
                    sessionRepository.startSession(session)
                    loginUiState = LoginUiState.Success(user.uid)
                }else{
                    loginUiState = LoginUiState.Error("User is null")
                }
            }catch (e: Exception){
                println("====dffdfdfdf${e}")
                loginUiState = LoginUiState.Error(e.message.toString())
            }
        }
    }

    fun resetState(){
        loginUiState = LoginUiState.Idle
    }

}