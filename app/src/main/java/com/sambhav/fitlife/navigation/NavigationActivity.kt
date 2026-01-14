package com.sambhav.fitlife.navigation

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.rememberNavController
import com.sambhav.fitlife.viewmodel.ExerciseViewModel
import com.sambhav.fitlife.navigation.ui.theme.TestTheme

class NavigationActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TestTheme {


                //var exerciseDraft by remember {
                // mutableStateOf(ExerciseDraft())
                // }

                val navController = rememberNavController()
                val viewModel: ExerciseViewModel = viewModel()
                val selectedNavigationIndex = remember { mutableIntStateOf(0) }

                Scaffold(
                    bottomBar = {
                        NavigationBar(containerColor = Color.White) {
                            navigationItems.forEachIndexed { index, item ->
                                NavigationBarItem(
                                    selected = selectedNavigationIndex.intValue == index,
                                    onClick = {
                                        selectedNavigationIndex.intValue = index
                                        val route = when (index) {
                                            0 -> "home_screen"
                                            1 -> "weekly_screen"
                                            2 -> "checklist_screen"
                                            3 -> "profile_screen"
                                            else -> "home_screen"
                                        }
                                        navController.navigate(route) {
                                            popUpTo("home_screen") { inclusive = false }
                                            launchSingleTop = true
                                        }
                                    },
                                    icon = {
                                        Icon(item.icon, contentDescription = item.title)
                                    },
                                    label = {
                                        Text(
                                            item.title,
                                            color = if (index == selectedNavigationIndex.intValue)
                                                Color.Black else Color.Gray
                                        )
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "home_screen",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        composable("home_screen") {
                            val exercises by viewModel.exercises.collectAsState()
                            HomeScreen(
                                exercises = exercises,
                                onAddExerciseClick = {
                                    navController.navigate("add_exercise_screen")
                                },
                                onExerciseCheckedChange = { updatedExercise ->
                                    viewModel.toggleExercise(updatedExercise)
                                },
                                onExerciseClick = { exercise ->
                                    Log.d("NAVIGATION", "Exercise clicked: ${exercise.title}, ID: ${exercise.id}")
                                    Log.d("NAVIGATION", "Exercise ID length: ${exercise.id.length}")
                                    Log.d("NAVIGATION", "Exercise ID is empty: ${exercise.id.isEmpty()}")
                                    val route = "exercise_detail/${exercise.id}"
                                    Log.d("NAVIGATION", "Navigating to route: $route")
                                    navController.navigate(route)
                                },
                                onEditExercise = { exercise ->
                                    navController.navigate("edit_exercise_screen/${exercise.id}")
                                },
                                onDeleteExercise = { exercise ->
                                    Log.d("NAVIGATION", "Deleting exercise: ${exercise.title}")
                                    viewModel.deleteExerciseById(exercise.id)
                                }
                            )
                        }

                        composable("weekly_screen") { 
                            val exercises by viewModel.exercises.collectAsState()
                            WeeklyScreen(exercises = exercises)
                        }
                        composable("checklist_screen") { 
                            val exercises by viewModel.exercises.collectAsState()
                            CheckListScreen(exercises = exercises)
                        }
                        composable("profile_screen") { ProfileScreen(navController = navController) }

                        composable("add_exercise_screen") {
                            AddExerciseScreen(
                                onAddExercise = { exercise ->
                                    viewModel.addExercise(exercise)
                                    navController.popBackStack()
                                }
                            )
                        }
                        composable(
                            route = "edit_exercise_screen/{exerciseId}",
                            arguments = listOf(
                                navArgument("exerciseId") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            val exerciseId =
                                backStackEntry.arguments?.getString("exerciseId")
                                    ?: return@composable

                            val exercise =
                                viewModel.getExerciseById(exerciseId) ?: return@composable

                            EditExerciseScreen(
                                exerciseId = exerciseId,
                                exercise = exercise,
                                onBack = {
                                    navController.popBackStack()
                                },
                                onSave = {
                                    viewModel.updateExercise(it)
                                    navController.popBackStack()
                                },
                                onCancel = {
                                    navController.popBackStack()
                                }
                            )
                        }
                        composable(
                            route = "exercise_detail/{exerciseId}",
                            arguments = listOf(
                                navArgument("exerciseId") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->

                            val exerciseId =
                                backStackEntry.arguments?.getString("exerciseId")
                                    ?: return@composable

                            Log.d("NAVIGATION", "ExerciseDetailScreen: exerciseId = $exerciseId")

                            ExerciseDetailScreen(
                                exerciseId = exerciseId,
                                onBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}


