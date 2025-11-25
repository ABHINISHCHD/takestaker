package com.example.notestaker.Data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface SessionDao{
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSession(session: UserSession)

    @Query("SELECT * FROM user_session WHERE id = 1")
    fun getActiveSession(): Flow<UserSession>

    @Query("DELETE FROM user_session")
    suspend fun clearSession()
}