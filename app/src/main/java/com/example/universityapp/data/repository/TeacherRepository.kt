package com.example.universityapp.data.repository

import com.example.universityapp.data.local.CourseDao
import com.example.universityapp.data.local.SubscribeDao
import com.example.universityapp.data.model.Course
import com.example.universityapp.data.model.Subscribe
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TeacherRepository @Inject constructor(
    private val courseDao: CourseDao,
    private val subscribeDao: SubscribeDao
) {

    // Gets all courses taught by this specific teacher
    fun getCoursesForTeacher(teacherId: Int): Flow<List<Course>> {
        return courseDao.getCoursesForTeacher(teacherId)
    }

    // Teacher declares a new course
    suspend fun declareCourse(course: Course) {
        courseDao.insert(course)
    }

    // Gets all enrollments for a specific course
    fun getStudentsForCourse(courseId: Int): Flow<List<Subscribe>> {
        return subscribeDao.getSubscriptionsForCourse(courseId)
    }

    // Teacher enters a grade for a student
    suspend fun enterGrade(subscription: Subscribe) {
        subscribeDao.updateGrade(subscription)
    }
}