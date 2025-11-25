package com.example.notestaker.Data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_session")
data class UserSession(
    @PrimaryKey val id: Int = 1,
    val uid: String,
    val name: String,
    val email: String
)