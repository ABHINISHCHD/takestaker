package com.example.notestaker.ui.theme.screen.Authentication

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notestaker.Data.SessionRepository
import com.example.notestaker.Data.UserSession
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

sealed class SignupState {
    data object Idle : SignupState()
    data object Loading : SignupState()
    data class Success(val uid: String) : SignupState()
    data class Error(val message: String) : SignupState()
}

class SignupViewModel(application: Application) : AndroidViewModel(application){
    var signupUiState: SignupState by mutableStateOf(SignupState.Idle)
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()

    private val sessionRepository: SessionRepository = SessionRepository(application)
    fun signup(email: String, password: String, name: String) {
        if(signupUiState == SignupState.Loading) return

        if(name.isBlank() || password.isBlank() || email.isBlank()){
            signupUiState = SignupState.Error("Name, email and password cannot be empty")
            return
        }
        if(password.length < 8){
            signupUiState = SignupState.Error("Password must be at least 8 characters long")
            return
        }
        signupUiState = SignupState.Loading
        viewModelScope.launch {
            try {
                val authResult = auth.createUserWithEmailAndPassword(email,password).await()
                val user = authResult.user
                if(user != null){
                    saveUserProfile(user.uid,name,email)
                    val session = UserSession(uid = user.uid,name = name, email = email)
                    sessionRepository.startSession(session)
                    signupUiState = SignupState.Success(user.uid)
                }else{
                    signupUiState = SignupState.Error("User is null")
                }

            }catch (e: Exception){
                signupUiState = SignupState.Error(e.message.toString())
            }
        }
    }
    private suspend fun saveUserProfile(uInt: String, name: String, email: String){
        val user = hashMapOf(
            "uid" to uInt,
            "name" to name,
            "email" to email
        )

        firestore.collection("users").document(uInt).set(user).await()
    }

    fun resetState(){
        signupUiState = SignupState.Idle
    }
}
