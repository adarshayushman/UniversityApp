package com.example.universityapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.universityapp.data.model.Subscribe
import kotlinx.coroutines.flow.Flow

@Dao
interface SubscribeDao {
    // This is how a student enrolls
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun subscribeToCourse(subscription: Subscribe)

    // This is how a teacher enters a grade
    @Update

    suspend fun updateGrade(subscription: Subscribe)

    // Gets all subscriptions (and grades) for one student
    @Query("SELECT * FROM subscriptions WHERE studentId = :studentId")
    fun getSubscriptionsForStudent(studentId: Int): Flow<List<Subscribe>>

    // Gets all students enrolled in one course
    @Query("SELECT * FROM subscriptions WHERE courseId = :courseId")
    fun getSubscriptionsForCourse(courseId: Int): Flow<List<Subscribe>>
}