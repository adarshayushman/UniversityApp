package com.example.universityapp.data.repository

import com.example.universityapp.data.local.CourseDao
import com.example.universityapp.data.local.SubscribeDao
import com.example.universityapp.data.model.Course
import com.example.universityapp.data.model.Subscribe
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class StudentRepository @Inject constructor(
    private val courseDao: CourseDao,
    private val subscribeDao: SubscribeDao
) {

    // Gets a student's list of enrollments (and their grades)
    fun getSubscriptionsForStudent(studentId: Int): Flow<List<Subscribe>> {
        return subscribeDao.getSubscriptionsForStudent(studentId)
    }

    // Gets all courses available for a student's level
    fun getCoursesForLevel(level: String): Flow<List<Course>> {
        return courseDao.getCoursesForLevel(level)
    }

    // Enrolls a student in a course
    suspend fun enrollInCourse(studentId: Int, courseId: Int) {
        val newSubscription = Subscribe(
            studentId = studentId,
            courseId = courseId,
            grade = null // Grade is null when first enrolling
        )
        subscribeDao.subscribeToCourse(newSubscription)
    }

    // A helper function to get a single course's details (for the coefficient)
    // Note: We'd need to add the query to CourseDao for this to be efficient
    // For now, we'll get all courses and filter in the ViewModel.
}