package com.example.universityapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.universityapp.ui.navigation.AppNavHost
import com.example.universityapp.ui.theme.UniversityAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint // 1. ADD THIS ANNOTATION
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UniversityAppTheme {
                // 2. REPLACE THE Scaffold/Greeting
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 3. CALL YOUR NEW NAV HOST
                    AppNavHost()
                }
            }
        }
    }
}