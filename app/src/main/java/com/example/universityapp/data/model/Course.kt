package com.example.universityapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class Course(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val courseName: String,
    val teacherId: Int, // This links to a Teacher's ID
    val level: String, // Which level this course is for
    val coefficient: Int // The ECTS (weight) for grade calculation
)