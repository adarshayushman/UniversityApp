package com.example.universityapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.universityapp.data.model.Course
import com.example.universityapp.data.model.Student
import com.example.universityapp.data.model.Subscribe
import com.example.universityapp.data.model.Teacher

@Database(
    entities = [Student::class, Teacher::class, Course::class, Subscribe::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao
    abstract fun teacherDao(): TeacherDao
    abstract fun courseDao(): CourseDao
    abstract fun subscribeDao(): SubscribeDao
}