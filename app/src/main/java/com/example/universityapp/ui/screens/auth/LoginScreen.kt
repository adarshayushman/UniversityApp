package com.example.universityapp.ui.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.universityapp.data.repository.AuthRepository
import com.example.universityapp.ui.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    // These are "callbacks" that tell the NavHost what to do
    onLoginSuccess: (AuthRepository.LoginResult) -> Unit,
    onNavigateToRegister: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel() // Automatically gets the ViewModel from Hilt
) {
    // Collect all the states from the ViewModel
    val loginResult by viewModel.loginResult.collectAsState()
    val username by viewModel.loginUsername.collectAsState()
    val password by viewModel.loginPassword.collectAsState()
    val error by viewModel.loginError.collectAsState()

    // This "LaunchedEffect" listens for a change in loginResult
    LaunchedEffect(loginResult) {
        val result = loginResult
        // When loginResult is not null and not an Error, we tell the NavHost to navigate
        if (result != null && result !is AuthRepository.LoginResult.Error) {
            onLoginSuccess(result) // This triggers the navigation
            viewModel.resetLoginResult() // Reset the event
        }
    }

    // --- This is the UI (View) part ---
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome!", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(32.dp))

        // Username Field
        OutlinedTextField(
            value = username,
            onValueChange = { viewModel.loginUsername.value = it },
            label = { Text("Username") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        // Password Field
        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.loginPassword.value = it },
            label = { Text("Password") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(), // Hides the password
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

        // Login Button
        Button(
            onClick = { viewModel.onLoginClicked() }, // Calls the ViewModel function
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }
        Spacer(Modifier.height(8.dp))

        // Register Button
        TextButton(onClick = onNavigateToRegister) { // Calls the navigation callback
            Text("Don't have an account? Register")
        }
    }
}