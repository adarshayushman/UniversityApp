package com.example.universityapp.ui.screens.teacher

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.universityapp.data.model.Course
import com.example.universityapp.data.model.Subscribe
import com.example.universityapp.ui.viewmodel.TeacherViewModel

@Composable
fun TeacherStudentListScreen(
    viewModel: TeacherViewModel = hiltViewModel() // Gets the shared TeacherViewModel
) {
    val selectedCourseId by viewModel.selectedCourseId.collectAsState()

    // We re-use the same logic. If no course is selected, show the list.
    // If a course IS selected, show the students.
    if (selectedCourseId == null) {
        CourseSelectionList(viewModel)
    } else {
        StudentList(viewModel)
    }

    // This makes sure that when we leave this screen and come back,
    // we are back at the course selection list.
    DisposableEffect(Unit) {
        onDispose {
            viewModel.clearCourseSelection()
        }
    }
}

// --- Composable 1: Course Selection List ---
@Composable
private fun CourseSelectionList(viewModel: TeacherViewModel) {
    val courses by viewModel.teacherCourses.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            "Select a Course to View Students",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(courses) { course ->
                CourseItem(course = course, onClick = {
                    viewModel.selectCourse(course.id)
                })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CourseItem(course: Course, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = course.courseName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = course.level,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// --- Composable 2: Student List (Read-Only) ---
@Composable
private fun StudentList(viewModel: TeacherViewModel) {
    val students by viewModel.studentsForSelectedCourse.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        // Back Button
        IconButton(onClick = { viewModel.clearCourseSelection() }) {
            // 3. USE THE CORRECT ICON
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to course list")
        }
        Spacer(Modifier.height(8.dp))

        Text(
            "Enrolled Students",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        if (students.isEmpty()) {
            Text("No students are enrolled in this course yet.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(students) { student ->
                    StudentListItem(subscription = student)
                }
            }
        }
    }
}

@Composable
private fun StudentListItem(subscription: Subscribe) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // TODO: Show Student Name
            Text(
                "Student ID: ${subscription.studentId}",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
            )

            // Show the grade if it exists, or "N/A"
            val gradeText = subscription.grade?.toString() ?: "N/A"
            Text(
                text = "Grade: $gradeText",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}