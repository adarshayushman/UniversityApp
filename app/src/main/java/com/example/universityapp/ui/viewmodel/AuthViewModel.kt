package com.example.universityapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.universityapp.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    // This holds the result of the login attempt for the UI to observe
    private val _loginResult = MutableStateFlow<AuthRepository.LoginResult?>(null)
    val loginResult = _loginResult.asStateFlow()

    // --- Login Screen State ---
    val loginUsername = MutableStateFlow("")
    val loginPassword = MutableStateFlow("")
    val loginError = MutableStateFlow<String?>(null)

    // This function is called when the user clicks the "Login" button
    fun onLoginClicked() {
        // We run this in a 'viewModelScope' coroutine, as the repository function is 'suspend'
        viewModelScope.launch {
            val result = authRepository.login(loginUsername.value, loginPassword.value)
            _loginResult.value = result // Post the result for the UI to see

            if (result is AuthRepository.LoginResult.Error) {
                loginError.value = "Invalid username or password"
            } else {
                loginError.value = null // Clear any previous errors
            }
        }
    }

    // Call this from the UI after handling the login result to prevent re-triggering
    fun resetLoginResult() {
        _loginResult.value = null
    }

    // --- Register Screen State ---
    val regUsername = MutableStateFlow("")
    val regPassword = MutableStateFlow("")
    val regLevel = MutableStateFlow("") // For Student's level
    val regRole = MutableStateFlow("Student") // Default role
    val regError = MutableStateFlow<String?>(null)

    // This function is called when the user clicks the "Register" button
    fun onRegisterClicked(onRegisterSuccess: () -> Unit) {
        // Basic validation
        if (regUsername.value.isBlank() || regPassword.value.isBlank()) {
            regError.value = "Username and password cannot be empty"
            return
        }
        if (regRole.value == "Student" && regLevel.value.isBlank()) {
            regError.value = "Student level cannot be empty"
            return
        }

        viewModelScope.launch {
            // We check the role and create the correct user object
            if (regRole.value == "Student") {
                val newStudent = com.example.universityapp.data.model.Student(
                    username = regUsername.value,
                    passwordHash = regPassword.value, // Note: In a real app, hash this!
                    level = regLevel.value
                )
                authRepository.registerStudent(newStudent)
            } else { // Role is "Teacher"
                val newTeacher = com.example.universityapp.data.model.Teacher(
                    username = regUsername.value,
                    passwordHash = regPassword.value
                )
                authRepository.registerTeacher(newTeacher)
            }

            // Call the success callback to trigger navigation
            onRegisterSuccess()
        }
    }

}