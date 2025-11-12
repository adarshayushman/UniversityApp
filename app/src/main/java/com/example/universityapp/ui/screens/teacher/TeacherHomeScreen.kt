package com.example.universityapp.ui.screens.teacher

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TeacherHomeScreen(
    // These callbacks will be used to navigate
    onNavigateToDeclareCourse: () -> Unit,
    onNavigateToEnterGrades: () -> Unit,
    onNavigateToViewStudents: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Teacher Dashboard",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(Modifier.height(48.dp))

        // Button for "Declare Courses"
        Button(onClick = onNavigateToDeclareCourse, modifier = Modifier.fillMaxWidth()) {
            Text("Declare a New Course")
        }
        Spacer(Modifier.height(16.dp))

        // Button for "Enter Grades" [cite: 729]
        Button(onClick = onNavigateToEnterGrades, modifier = Modifier.fillMaxWidth()) {
            Text("Enter Grades for a Course")
        }
        Spacer(Modifier.height(16.dp))

        // Button for "View Enrolled Students" [cite: 730]
        Button(onClick = onNavigateToViewStudents, modifier = Modifier.fillMaxWidth()) {
            Text("View Enrolled Students")
        }
    }
}