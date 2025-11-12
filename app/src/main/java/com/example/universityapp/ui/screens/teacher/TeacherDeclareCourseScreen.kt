package com.example.universityapp.ui.screens.teacher

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.universityapp.ui.viewmodel.TeacherViewModel

@Composable
fun TeacherDeclareCourseScreen(
    onCourseDeclared: () -> Unit,
    viewModel: TeacherViewModel = hiltViewModel() // Gets the shared TeacherViewModel
) {
    // Collect all the states from the ViewModel
    val courseName by viewModel.newCourseName.collectAsState()
    val courseLevel by viewModel.newCourseLevel.collectAsState()
    val courseCoefficient by viewModel.newCourseCoefficient.collectAsState()
    val error by viewModel.declareCourseError.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Declare New Course", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(32.dp))

        // Course Name Field
        OutlinedTextField(
            value = courseName,
            onValueChange = { viewModel.newCourseName.value = it },
            label = { Text("Course Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        // Course Level Field
        OutlinedTextField(
            value = courseLevel,
            onValueChange = { viewModel.newCourseLevel.value = it },
            label = { Text("Level (e.g., Year 1)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        // Course Coefficient (ECTS) Field
        OutlinedTextField(
            value = courseCoefficient,
            onValueChange = { viewModel.newCourseCoefficient.value = it },
            label = { Text("Coefficient (ECTS)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Show error message if it exists
        if (error != null) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = error!!,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Spacer(Modifier.height(24.dp))

        // Declare Course Button
        Button(
            onClick = { viewModel.onDeclareCourseClicked(onCourseDeclared) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Declare Course")
        }
    }
}