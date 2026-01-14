package com.sambhav.fitlife.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sambhav.fitlife.data.Exercise
import com.sambhav.fitlife.data.ExerciseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ExerciseViewModel : ViewModel() {

    private val repository = ExerciseRepository()

    // 🔥 Firestore → Flow → StateFlow (single source of truth)
    val exercises: StateFlow<List<Exercise>> =
        repository.observeExercises()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )

    fun addExercise(exercise: Exercise) {
        repository.addExercise(exercise)
    }

    fun toggleExercise(exercise: Exercise) {
        // ✅ ONLY update Firestore
        repository.updateExercise(exercise)
    }

    fun updateExercise(exercise: Exercise) {
        repository.updateExercise(exercise)
    }

    fun deleteExerciseById(exerciseId: String) {
        repository.deleteExerciseById(exerciseId)
    }

    fun getExerciseById(id: String): Exercise? {
        return exercises.value.find { it.id == id }
    }

    fun getExerciseFlowById(exerciseId: String): Flow<Exercise?> {
        return repository.getExerciseFlowById(exerciseId)
    }
}
