package com.example.universityapp.ui.screens.student

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.universityapp.ui.viewmodel.StudentViewModel

@Composable
fun StudentEnrollScreen(
    viewModel: StudentViewModel = hiltViewModel() // Gets the shared StudentViewModel
) {
    // Observe the new list of available courses
    val availableCourses by viewModel.availableCourses.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Enroll in Courses",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        if (availableCourses.isEmpty()) {
            Text(
                "No new courses available for your level, or you are already enrolled in all of them.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentHeight(align = Alignment.CenterVertically)
            )
        } else {
            // A scrollable list of available courses
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(availableCourses) { course ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = course.courseName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "ECTS: ${course.coefficient}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            // Enroll Button
                            Button(
                                onClick = { viewModel.enrollInCourse(course.id) },
                                modifier = Modifier.padding(start = 16.dp)
                            ) {
                                Text("Enroll")
                            }
                        }
                    }
                }
            }
        }
    }
}