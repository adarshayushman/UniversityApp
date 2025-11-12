package com.example.universityapp.ui.viewmodel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.universityapp.data.model.Course
import com.example.universityapp.data.model.Subscribe
import com.example.universityapp.data.repository.StudentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

// This class will hold the combined data for the UI
data class StudentGradeDetails(
    val courseName: String,
    val grade: Double,
    val coefficient: Int
)

@HiltViewModel
class StudentViewModel @Inject constructor(
    private val studentRepository: StudentRepository,
    savedStateHandle: SavedStateHandle // This gets navigation arguments
) : ViewModel() {

    // 1. GET THE STUDENT'S ID AND LEVEL FROM NAVIGATION
    private val studentId: StateFlow<Int> = savedStateHandle.getStateFlow("studentId", 0)
    private val level: StateFlow<String> = savedStateHandle.getStateFlow("level", "")

    // 2. GET ALL COURSES FOR THE STUDENT'S LEVEL (to find coefficients)
    // flatMapLatest automatically re-runs this query when 'level' changes
    private val allCourses: StateFlow<List<Course>> = level.flatMapLatest { studentLevel ->
        studentRepository.getCoursesForLevel(studentLevel)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // 3. GET THE STUDENT'S ENROLLMENTS (COURSES + GRADES)
    // flatMapLatest automatically re-runs this query when 'studentId' changes
    private val subscriptions: StateFlow<List<Subscribe>> = studentId.flatMapLatest { id ->
        studentRepository.getSubscriptionsForStudent(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // 4. COMBINE THE DATA TO GET GRADE DETAILS
    val gradeDetails: StateFlow<List<StudentGradeDetails>> =
        combine(subscriptions, allCourses) { subs, courses ->
            subs
                .filter { it.grade != null } // Only show graded courses
                .mapNotNull { sub ->
                    // Find the matching course to get its name and coefficient
                    val course = courses.find { it.id == sub.courseId }
                    if (course != null) {
                        StudentGradeDetails(
                            courseName = course.courseName,
                            grade = sub.grade!!,
                            coefficient = course.coefficient
                        )
                    } else {
                        null // Course not found, skip it
                    }
                }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // 5. CALCULATE THE FINAL WEIGHTED GRADE (THE BUSINESS LOGIC)
    val finalGrade: StateFlow<Double> = gradeDetails.combine(gradeDetails) { details, _ ->
        val totalWeightedScore = details.sumOf { it.grade * it.coefficient }
        val totalCoefficients = details.sumOf { it.coefficient }

        if (totalCoefficients > 0) {
            // Round to 2 decimal places
            (totalWeightedScore / totalCoefficients * 100).toInt() / 100.0
        } else {
            0.0 // Avoid division by zero
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    // 6. CREATE A LIST OF AVAILABLE COURSES FOR ENROLLMENT
    val availableCourses: StateFlow<List<Course>> =
        combine(allCourses, subscriptions) { courses, subs ->
            // Get a list of course IDs the student is already enrolled in
            val enrolledCourseIds = subs.map { it.courseId }.toSet()

            // Filter the 'allCourses' list to remove ones they are already in
            courses.filter { it.id !in enrolledCourseIds }

        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // 7. FUNCTION TO ENROLL IN A COURSE
    fun enrollInCourse(courseId: Int) {
        viewModelScope.launch {
            studentRepository.enrollInCourse(studentId.value, courseId)
        }
    }
}