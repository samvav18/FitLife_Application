package com.sambhav.fitlife.navigation

data class ExerciseDraft(
    val title: String = "",
    val day: WeekDay? = null,
    val instructions: String = "",
    val sets: String = "",
    val reps: String = "",
    val equipment: String = "",
    val imageUrl: String? = null //
)
