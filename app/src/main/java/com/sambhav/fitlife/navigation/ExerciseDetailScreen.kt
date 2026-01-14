package com.sambhav.fitlife.navigation

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import coil.compose.rememberAsyncImagePainter
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sambhav.fitlife.viewmodel.ExerciseViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import  androidx.compose.runtime.mutableStateOf
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.ui.platform.LocalContext


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseDetailScreen(
    exerciseId: String,
    viewModel: ExerciseViewModel = viewModel(),
    onDelete: (String) -> Unit = {},
    onBack: () -> Unit

) {
    val context = LocalContext.current
    Log.d("EXERCISE_DETAIL", "ExerciseDetailScreen called with exerciseId: $exerciseId")
    
    // Get exercises from StateFlow
    val exercises by viewModel.exercises.collectAsState()
    val exercise = exercises.find { it.id == exerciseId }
    
    Log.d("EXERCISE_DETAIL", "Exercise found: $exercise")
    Log.d("EXERCISE_DETAIL", "Total exercises in list: ${exercises.size}")

    if(exercise == null){
        Log.d("EXERCISE_DETAIL", "Exercise is null, showing error and debug info")
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Exercise not found", fontSize = 18.sp, color = Color.Red)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Exercise ID: $exerciseId", fontSize = 14.sp, color = Color.Gray)
                Text("Total exercises: ${exercises.size}", fontSize = 12.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Available IDs:", fontSize = 12.sp, color = Color.Gray)
                exercises.take(5).forEach { ex ->
                    Text("- ${ex.id}: ${ex.title}", fontSize = 10.sp, color = Color.Gray)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = onBack) {
                    Text("Go Back")
                }
            }
        }
        return
    }

    val currentExercise = exercise
    var showDeleteDialog by remember { mutableStateOf(false) }

    //val viewModel: ExerciseViewModel = viewModel()
    //val exercise = viewModel.getExerciseById(exerciseId) ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Exercise Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
            //verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column{
                if (!currentExercise.imageUrl.isNullOrBlank()) {
                    Image(
                        painter = rememberAsyncImagePainter(currentExercise.imageUrl),
                        contentDescription = currentExercise.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )
                }
                Spacer(Modifier.height(16.dp))

                Text(
                text = currentExercise.title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(8.dp))

                // Add workout day display
                if (!currentExercise.day.isNullOrBlank()) {
                    Text(
                        text = "Workout Day: ${currentExercise.day}",
                        fontSize = 16.sp,
                        color = Color(0xFF0D47A1),
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(8.dp))
                }

                Text(
                text = "Sets: ${currentExercise.sets} • Reps: ${currentExercise.reps}",
                color = Color.Gray
            )
                Spacer(Modifier.height(12.dp))
                if (currentExercise.instructions.isNotBlank()) {
                    Text(
                        text = "Instructions",
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Text(text = currentExercise.instructions)
                Spacer(Modifier.height(12.dp))
            }
            if (currentExercise.equipment.isNotBlank()) {
                Text(
                    text = "Equipment",
                    fontWeight = FontWeight.SemiBold
                )
                Text(text = currentExercise.equipment)
            }
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    showDeleteDialog = true
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Delete Exercise", color = Color.White)
            }
        }
    }
    
    // Delete confirmation dialog
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { 
                Text("Delete Exercise")
            },
            text = { 
                Text("Are you sure you want to delete this exercise? This action cannot be undone.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteExerciseById(exerciseId)
                        Toast.makeText(context, "Exercise deleted", Toast.LENGTH_SHORT).show()
                        onBack()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text("Delete", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
