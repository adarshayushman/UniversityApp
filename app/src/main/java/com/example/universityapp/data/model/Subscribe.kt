package com.example.universityapp.data.model

import androidx.room.Entity

// This table links Students to Courses and stores their grade
@Entity(tableName = "subscriptions", primaryKeys = ["studentId", "courseId"])
data class Subscribe(
    val studentId: Int, // Links to a Student's ID
    val courseId: Int, // Links to a Course's ID
    val grade: Double? = null // Nullable, because a student might not have a grade yet
)