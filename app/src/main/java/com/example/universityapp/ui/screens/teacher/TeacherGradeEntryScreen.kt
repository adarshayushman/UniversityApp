package com.example.universityapp.ui.screens.teacher

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.universityapp.data.model.Course
import com.example.universityapp.data.model.Subscribe
import com.example.universityapp.ui.viewmodel.TeacherViewModel

@Composable
fun TeacherGradeEntryScreen(
    viewModel: TeacherViewModel = hiltViewModel() // Gets the shared TeacherViewModel
) {
    val selectedCourseId by viewModel.selectedCourseId.collectAsState()

    // Show the Course Selection list or the Student Grade list
    if (selectedCourseId == null) {
        CourseSelectionList(viewModel)
    } else {
        StudentGradeList(viewModel)
    }
}

// --- Composable 1: Course Selection List ---
@Composable
private fun CourseSelectionList(viewModel: TeacherViewModel) {
    val courses by viewModel.teacherCourses.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            "Select a Course",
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

// --- Composable 2: Student Grade List ---
@Composable
private fun StudentGradeList(viewModel: TeacherViewModel) {
    val students by viewModel.studentsForSelectedCourse.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        // Back Button
        IconButton(onClick = { viewModel.clearCourseSelection() }) {
            // Use the correct icon
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to course list")
        }
        Spacer(Modifier.height(8.dp))

        Text(
            "Enter Grades",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        if (students.isEmpty()) {
            Text("No students are enrolled in this course yet.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(students) { student -> // This line is now correct
                    StudentGradeItem(
                        subscription = student, // This line is now correct
                        onGradeChange = { newGradeString ->
                            viewModel.updateGrade(student, newGradeString)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun StudentGradeItem(
    subscription: Subscribe,
    onGradeChange: (String) -> Unit
) {
    // We use a local state for the text field to make it responsive
    var grade by remember(subscription.grade) {
        mutableStateOf(subscription.grade?.toString() ?: "")
    }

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

            OutlinedTextField(
                value = grade,
                onValueChange = {
                    grade = it // Update local text
                    onGradeChange(it) // Send new grade to ViewModel
                },
                label = { Text("Grade") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.width(100.dp)
            )
        }
    }
}