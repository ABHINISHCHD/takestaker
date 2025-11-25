package com.example.notestaker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.notestaker.Data.SessionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn


class mainViewModel(application: Application): AndroidViewModel(application){
    private val sessionRepository: SessionRepository = SessionRepository(application)

    val isLoggedIn: StateFlow<Boolean> = sessionRepository.activeSession
        .map {
            it != null
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )
}