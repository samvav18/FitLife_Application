package com.sambhav.fitlife.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import android.util.Log

class ExerciseRepository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    private fun userExercisesRef() =
        run {
            val uid = auth.currentUser?.uid
                ?: throw IllegalStateException("User not logged in")

            Log.d("FIRESTORE_PATH", "users/$uid/exercises")

            db.collection("users")
                .document(uid)
                .collection("exercises")
        }

    fun addExercise(exercise: Exercise) {
        val ref = userExercisesRef()
        val id = ref.document().id
        ref.document(id).set(exercise.copy(id = id))
    }

    fun updateExercise(exercise: Exercise) {
        userExercisesRef()
            .document(exercise.id)
            .set(exercise)
    }

    fun observeExercises(): Flow<List<Exercise>> = callbackFlow {

        val listener = userExercisesRef()
            .addSnapshotListener { snapshot, error ->

                if (error != null || snapshot == null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }

                val list = snapshot.documents.mapNotNull {
                    it.toObject(Exercise::class.java)
                }

                Log.d("FIRESTORE", "Exercises received = ${list.size}")
                trySend(list)
            }

        awaitClose { listener.remove() }
    }

    fun deleteExerciseById(exerciseiId: String) {
        userExercisesRef()
            .document(exerciseiId)
            .delete()
    }
    fun getExerciseFlowById(exerciseId: String): Flow<Exercise?> = callbackFlow {
        Log.d("REPO", "Getting exercise flow for ID: $exerciseId")
        val listener = userExercisesRef()
            .document(exerciseId)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    Log.e("REPO", "Error getting exercise: $error")
                    trySend(null)
                    return@addSnapshotListener
                }

                val exercise = snapshot?.toObject(Exercise::class.java)
                Log.d("REPO", "Exercise from Firestore: $exercise")
                trySend(exercise)
            }
        awaitClose {
            listener.remove()
        }
    }
}


