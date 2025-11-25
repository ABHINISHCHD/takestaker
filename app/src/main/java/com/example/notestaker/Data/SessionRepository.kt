package com.example.notestaker.Data

import android.app.Application
import kotlinx.coroutines.flow.Flow


class SessionRepository(application: Application){
    private val sessionDao: SessionDao
    init {
        val database = AppDatabase.getDatabase(application)
        sessionDao = database.SessionDao()
    }
    val activeSession: Flow<UserSession?> = sessionDao.getActiveSession()

    suspend fun startSession(session: UserSession){
        sessionDao.saveSession(session)
    }
    suspend fun endSession(){
        sessionDao.clearSession()

    }
}