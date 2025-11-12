package com.example.universityapp.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.universityapp.data.model.Course
import com.example.universityapp.data.model.Subscribe // <-- THE MISSING IMPORT
import com.example.universityapp.data.repository.TeacherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeacherViewModel @Inject constructor(
    private val teacherRepository: TeacherRepository,
    savedStateHandle: SavedStateHandle // This gets navigation arguments
) : ViewModel() {

    // 1. GET THE TEACHER'S ID FROM NAVIGATION
    private val teacherId: StateFlow<Int> = savedStateHandle.getStateFlow("teacherId", 0)

    // 2. GET THE LIST OF COURSES TAUGHT BY THIS TEACHER
    // flatMapLatest automatically re-runs this query when 'teacherId' changes
    val teacherCourses: StateFlow<List<Course>> = teacherId.flatMapLatest { id ->
        teacherRepository.getCoursesForTeacher(id)
    }.stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000), emptyList())

    // --- State for "Declare Course" Screen ---
    val newCourseName = MutableStateFlow("")
    val newCourseLevel = MutableStateFlow("")
    val newCourseCoefficient = MutableStateFlow("")
    val declareCourseError = MutableStateFlow<String?>(null)

    // 3. BUSINESS LOGIC TO DECLARE A NEW COURSE
    fun onDeclareCourseClicked(onSuccess: () -> Unit) {
        val coeff = newCourseCoefficient.value.toIntOrNull()

        // Validation
        if (newCourseName.value.isBlank() || newCourseLevel.value.isBlank() || coeff == null) {
            declareCourseError.value = "All fields must be filled correctly"
            return
        }

        declareCourseError.value = null // Clear any old errors

        viewModelScope.launch {
            val newCourse = Course(
                courseName = newCourseName.value,
                teacherId = teacherId.value, // Link course to this teacher
                level = newCourseLevel.value,
                coefficient = coeff
            )
            teacherRepository.declareCourse(newCourse)

            // Clear the fields
            newCourseName.value = ""
            newCourseLevel.value = ""
            newCourseCoefficient.value = ""

            onSuccess() // Trigger navigation back
        }
    }

    // --- State for "Grade Entry" Screen ---
    private val _selectedCourseId = MutableStateFlow<Int?>(null)
    val selectedCourseId = _selectedCourseId.asStateFlow()

    // This Flow automatically updates when the selected course changes
    val studentsForSelectedCourse: StateFlow<List<Subscribe>> = _selectedCourseId.flatMapLatest { id ->
        if (id != null) {
            teacherRepository.getStudentsForCourse(id)
        } else {
            emptyFlow() // Return an empty list if no course is selected
        }
    }.stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000), emptyList())

    // --- Business Logic for Grade Entry ---

    // Call this when a teacher clicks on a course to see the student list
    fun selectCourse(courseId: Int) {
        _selectedCourseId.value = courseId
    }

    // Call this to go back to the course selection list
    fun clearCourseSelection() {
        _selectedCourseId.value = null
    }

    // Call this to save a new grade for a student
    fun updateGrade(subscription: Subscribe, newGradeString: String) {
        val newGrade = newGradeString.toDoubleOrNull()
        if (newGrade != null) {
            // Create a copy of the subscription with the new grade
            val updatedSubscription = subscription.copy(grade = newGrade)
            viewModelScope.launch {
                teacherRepository.enterGrade(updatedSubscription)
            }
        }
    }
}