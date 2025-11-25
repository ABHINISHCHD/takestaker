package com.example.notestaker.ui.theme.screen.drawer

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notestaker.Data.NotesRepository
import com.example.notestaker.Data.SessionRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch


class DrawerViewModel(application: Application) : AndroidViewModel(application){
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private  val sessionRepository = SessionRepository(application)
    private val notesRepository = NotesRepository(application)
    fun logout(){
        viewModelScope.launch {
            sessionRepository.endSession()
            auth.signOut()
            notesRepository.delete()
        }
    }

}