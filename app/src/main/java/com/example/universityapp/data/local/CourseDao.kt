package com.example.universityapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.universityapp.data.model.Course
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(course: Course)

    // Gets all courses for a specific level (and updates automatically)
    @Query("SELECT * FROM courses WHERE level = :level")
    fun getCoursesForLevel(level: String): Flow<List<Course>>

    // Gets all courses taught by a specific teacher (and updates automatically)
    @Query("SELECT * FROM courses WHERE teacherId = :teacherId")
    fun getCoursesForTeacher(teacherId: Int): Flow<List<Course>>
}