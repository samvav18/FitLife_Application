package com.sambhav.fitlife.navigation

sealed class Screen(val rout: String) {
    object Home: Screen("home_screen")
    object Weekly: Screen("weekly_screen")
    object Checklist: Screen("checklist_screen")
    object Profile: Screen("profile_screen")
    object AddExerciseScreen : Screen("add_exercise_screen")
    object EditExerciseScreen : Screen("edit_exercise/{exerciseId}"){
        fun createRout(exerciseId: String): String{
            return "edit_exercise_screen/$exerciseId"
        }
    }
    object ExerciseDetailScreen : Screen("exercise_detail/{exerciseId}"){
        fun createRout(exerciseId: String): String {
            return "exercise_detail/$exerciseId"
        }
    }
}
