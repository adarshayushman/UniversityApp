package com.example.universityapp.ui.navigation
import com.example.universityapp.ui.screens.auth.LoginScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.navigation
import com.example.universityapp.data.repository.AuthRepository
import com.example.universityapp.ui.screens.auth.RegisterScreen
import com.example.universityapp.ui.screens.student.StudentHomeScreen
import com.example.universityapp.ui.screens.teacher.TeacherHomeScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.universityapp.ui.screens.student.StudentGradesScreen
import com.example.universityapp.ui.screens.student.StudentEnrollScreen
import com.example.universityapp.ui.screens.teacher.TeacherGradeEntryScreen
import com.example.universityapp.ui.screens.teacher.TeacherDeclareCourseScreen
import com.example.universityapp.ui.screens.teacher.TeacherStudentListScreen

@Composable
fun AppNavHost() {
    // This creates the navigation controller
    val navController = rememberNavController()

    // This is the main "host" that will swap screens
    NavHost(
        navController = navController,
        startDestination = Routes.AUTH_GRAPH // We start with the auth graph
    ) {

        // --- 1. AUTHENTICATION GRAPH ---
        // This is a "nested graph" for just login/register
        navigation(
            startDestination = Routes.LOGIN_SCREEN,
            route = Routes.AUTH_GRAPH
        ) {
            // Login Screen
            composable(Routes.LOGIN_SCREEN) {
                LoginScreen(
                    onLoginSuccess = { loginResult ->
                        val route = when (loginResult) {
                            is AuthRepository.LoginResult.StudentSuccess -> {
                                val student = loginResult.student
                                "${Routes.STUDENT_GRAPH}/${student.id}/${student.level}"
                            }
                            is AuthRepository.LoginResult.TeacherSuccess -> {
                                val teacher = loginResult.teacher
                                "${Routes.TEACHER_GRAPH}/${teacher.id}"
                            }
                            else -> {
                                Routes.AUTH_GRAPH // Fallback
                            }
                        }

                        // Navigate to the correct graph and clear the auth stack
                        navController.navigate(route) {
                            popUpTo(Routes.AUTH_GRAPH) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(Routes.REGISTER_SCREEN)
                    }
                )
            }

            // Register Screen
            composable(Routes.REGISTER_SCREEN) {
                RegisterScreen(
                    onRegisterSuccess = {
                        // After successful registration, go back to the login screen
                        navController.popBackStack()
                    }
                )
            }
        }

        // --- 2. STUDENT GRAPH ---
        // This is the nested graph for all screens *after* a student logs in [cite: 83]
        navigation(
            startDestination = Routes.STUDENT_HOME_SCREEN,
            // 1. Update route to include argument placeholders
            route = "${Routes.STUDENT_GRAPH}/{studentId}/{level}",
            // 2. Define the argument types
            arguments = listOf(
                navArgument("studentId") { type = NavType.IntType },
                navArgument("level") { type = NavType.StringType }
            )
        ) {
            // This is the main dashboard for students
            composable(Routes.STUDENT_HOME_SCREEN) {
                StudentHomeScreen(
                    onNavigateToCourses = {
                        navController.navigate(Routes.STUDENT_COURSES_SCREEN)
                    },
                    onNavigateToSubscriptions = {
                        navController.navigate(Routes.STUDENT_COURSES_SCREEN)
                    },
                    onNavigateToGrades = {
                        navController.navigate(Routes.STUDENT_GRADES_SCREEN)
                    },
                    onNavigateToFinalGrade = {
                        navController.navigate(Routes.STUDENT_GRADES_SCREEN)
                    }
                )

            }

            composable(Routes.STUDENT_GRADES_SCREEN) {
                StudentGradesScreen() // It automatically gets the shared StudentViewModel
            }

            composable(Routes.STUDENT_COURSES_SCREEN) {
                StudentEnrollScreen() // It automatically gets the shared StudentViewModel
            }
        }

        // --- 3. TEACHER GRAPH ---
        // This is the nested graph for all screens *after* a teacher logs in [cite: 88]
        navigation(
            startDestination = Routes.TEACHT_HOME_SCREEN,
            // 1. Update route to include argument placeholder
            route = "${Routes.TEACHER_GRAPH}/{teacherId}",
            // 2. Define the argument type
            arguments = listOf(
                navArgument("teacherId") { type = NavType.IntType }
            )
        ) {
            // This is the main dashboard for teachers
            composable(Routes.TEACHT_HOME_SCREEN) {
                TeacherHomeScreen(
                    onNavigateToDeclareCourse = {
                        navController.navigate(Routes.TEACHER_COURSES_SCREEN)
                    },
                    onNavigateToEnterGrades = {
                        navController.navigate(Routes.TEACHER_GRADE_ENTRY_SCREEN)
                    },
                    onNavigateToViewStudents = {
                        navController.navigate(Routes.TEACHER_STUDENT_LIST_SCREEN)
                    }
                )
            }

            // ADD THIS NEW COMPOSABLE
            composable(Routes.TEACHER_COURSES_SCREEN) {
                TeacherDeclareCourseScreen(
                    onCourseDeclared = {
                        navController.popBackStack() // Go back to the dashboard after declaring
                    }
                )
            }

            composable(Routes.TEACHER_GRADE_ENTRY_SCREEN) {
                TeacherGradeEntryScreen() // It automatically gets the shared TeacherViewModel
            }

            composable(Routes.TEACHER_STUDENT_LIST_SCREEN) {
                TeacherStudentListScreen()
            }
        }
    }
}