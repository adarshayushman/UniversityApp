package com.example.universityapp.ui.screens.student

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StudentHomeScreen(
    // These callbacks will be used to navigate
    onNavigateToCourses: () -> Unit,
    onNavigateToSubscriptions: () -> Unit,
    onNavigateToGrades: () -> Unit,
    onNavigateToFinalGrade: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Student Dashboard",
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(Modifier.height(48.dp))

        // Button for "Courses (filter by level)"
        Button(onClick = onNavigateToCourses, modifier = Modifier.fillMaxWidth()) {
            Text("View Courses") // [cite: 84]
        }
        Spacer(Modifier.height(16.dp))

        // Button for "My Subscriptions"
        Button(onClick = onNavigateToSubscriptions, modifier = Modifier.fillMaxWidth()) {
            Text("Enroll in Courses") // [cite: 85]
        }
        Spacer(Modifier.height(16.dp))

        // Button for "My Grades"
        Button(onClick = onNavigateToGrades, modifier = Modifier.fillMaxWidth()) {
            Text("My Grades") // [cite: 86]
        }
        Spacer(Modifier.height(16.dp))

        // Button for "Final Grade Summary"
        Button(onClick = onNavigateToFinalGrade, modifier = Modifier.fillMaxWidth()) {
            Text("Final Grade Summary") // [cite: 87]
        }
    }
}