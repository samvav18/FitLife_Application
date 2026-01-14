package com.sambhav.fitlife.data

data class Exercise(
    var id: String = "",
    var title: String = "",
    var day: String = "",
    var instructions: String = "",
    var sets: String = "",
    var reps: String = "",
    var equipment: String = "",
    var imageUrl: String? = null,
    var isCompleted: Boolean = false
)
