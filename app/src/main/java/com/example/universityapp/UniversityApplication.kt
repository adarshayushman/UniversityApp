package com.example.universityapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class UniversityApplication : Application() {
    // This class tells Hilt to start
}