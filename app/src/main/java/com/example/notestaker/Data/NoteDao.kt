package com.example.notestaker.Data

import android.util.Log
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao{
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes(): Flow<List<Note>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note)

    @Query("DELETE FROM notes WHERE uid = :noteId")
    suspend fun deleteNote(noteId: String)

    @Query("SELECT * FROM notes WHERE isFavorite = 1")
    fun getFavoriteNotes(): Flow<List<Note>>

    @Query("SELECT * FROM notes WHERE id = :noteId")
    suspend fun getNoteById(noteId: Int): Note?

    @Update
    suspend fun updateNote(note: Note)

    @Query("DELETE  FROM notes")
    suspend fun deleteAllNotes()

    @Transaction
    suspend fun  syncNotes(notes: List<Note>){
        deleteAllNotes()
        notes.forEach {
            Log.d("NotesRepository", "syncing note: $it")
            insertNote(it)
        }

    }
}