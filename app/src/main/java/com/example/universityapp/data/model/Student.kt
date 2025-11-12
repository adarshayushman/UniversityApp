package com.example.universityapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class Student(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val username: String,
    val passwordHash: String, // We'll store the password here
    val level: String // e.g., "Year 1" [cite: 664]
)