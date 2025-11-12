package com.example.universityapp.ui.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.universityapp.ui.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    // Collect all the registration states from the ViewModel
    val username by viewModel.regUsername.collectAsState()
    val password by viewModel.regPassword.collectAsState()
    val level by viewModel.regLevel.collectAsState()
    val role by viewModel.regRole.collectAsState()
    val error by viewModel.regError.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Create Account", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(32.dp))

        // --- Role Selection (Student/Teacher) ---
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = role == "Student",
                onClick = { viewModel.regRole.value = "Student" }
            )
            Text(
                text = "Student",
                modifier = Modifier
                    .selectable(
                        selected = role == "Student",
                        onClick = { viewModel.regRole.value = "Student" },
                        role = Role.RadioButton
                    )
                    .padding(end = 16.dp)
            )

            RadioButton(
                selected = role == "Teacher",
                onClick = { viewModel.regRole.value = "Teacher" }
            )
            Text(
                text = "Teacher",
                modifier = Modifier
                    .selectable(
                        selected = role == "Teacher",
                        onClick = { viewModel.regRole.value = "Teacher" },
                        role = Role.RadioButton
                    )
            )
        }
        Spacer(Modifier.height(16.dp))

        // --- Form Fields ---
        OutlinedTextField(
            value = username,
            onValueChange = { viewModel.regUsername.value = it },
            label = { Text("Username") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.regPassword.value = it },
            label = { Text("Password") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        // This field only shows if the "Student" role is selected
        if (role == "Student") {
            OutlinedTextField(
                value = level,
                onValueChange = { viewModel.regLevel.value = it },
                label = { Text("Level of Study (e.g., Year 1)") }, //
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }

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

        // Register Button
        Button(
            // We pass the onRegisterSuccess callback to the ViewModel
            onClick = { viewModel.onRegisterClicked(onRegisterSuccess) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register")
        }
    }
}