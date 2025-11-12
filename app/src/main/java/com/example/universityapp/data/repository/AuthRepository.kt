package com.example.universityapp.data.repository

import com.example.universityapp.data.local.StudentDao
import com.example.universityapp.data.local.TeacherDao
import com.example.universityapp.data.model.Student
import com.example.universityapp.data.model.Teacher
import javax.inject.Inject

// This class handles all login and registration logic [cite: 95]
class AuthRepository @Inject constructor(
    private val studentDao: StudentDao,
    private val teacherDao: TeacherDao
) {

    // A simple class to return the login result
    sealed class LoginResult {
        data class StudentSuccess(val student: Student) : LoginResult()
        data class TeacherSuccess(val teacher: Teacher) : LoginResult()
        object Error : LoginResult()
    }

    // This function will be called by our ViewModel to log in [cite: 35]
    suspend fun login(username: String, password: String): LoginResult {
        // First, try to find a student with that username
        val student = studentDao.getStudentByUsername(username)
        if (student != null && student.passwordHash == password) {
            // Found a student with matching password
            return LoginResult.StudentSuccess(student)
        }

        // If not a student, try to find a teacher
        val teacher = teacherDao.getTeacherByUsername(username)
        if (teacher != null && teacher.passwordHash == password) {
            // Found a teacher with matching password
            return LoginResult.TeacherSuccess(teacher)
        }

        // If no user was found, return an error
        return LoginResult.Error
    }

    // --- Registration Functions ---

    suspend fun registerStudent(student: Student) {
        studentDao.insert(student)
    }

    suspend fun registerTeacher(teacher: Teacher) {
        teacherDao.insert(teacher)
    }
}