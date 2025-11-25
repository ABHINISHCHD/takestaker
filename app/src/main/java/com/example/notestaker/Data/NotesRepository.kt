package com.example.notestaker.Data

import android.app.Application
import kotlinx.coroutines.flow.Flow

class NotesRepository(application: Application) {
    private val noteDao: NoteDao
    init {
        val database = AppDatabase.getDatabase(application)
        noteDao = database.noteDao()
    }

    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    suspend fun  insert(note: Note){
        noteDao.insertNote(note)
    }

    fun getFavNotes(): Flow<List<Note>>{
        return noteDao.getFavoriteNotes()
    }

    suspend fun getNoteById(noteId: Int): Note? {
        return noteDao.getNoteById(noteId)
    }

    suspend fun update(note: Note) {
        noteDao.updateNote(note)
    }

    suspend fun deletebyId(noteId: String){
        noteDao.deleteNote(noteId)
    }

    suspend fun delete(){
        noteDao.deleteAllNotes()
    }

    suspend fun syncNotes(notes: List<Note>){
        noteDao.syncNotes(notes)
    }

}