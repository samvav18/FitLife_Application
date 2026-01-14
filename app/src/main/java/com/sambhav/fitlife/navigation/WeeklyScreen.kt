package com.sambhav.fitlife.navigation

import com.sambhav.fitlife.data.Exercise
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sambhav.fitlife.R
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

@Composable
fun WeeklyScreen(exercises: List<Exercise>) {
    var selectedDay by remember { mutableStateOf("Monday") }
    
    // Sample exercises for each day (pre-stored data)
    val sampleExercises = listOf(
        Exercise(
            id = "sample_mon1",
            title = "Morning Cardio",
            day = "Monday",
            instructions = "Start with light jogging for 5 minutes, then increase pace",
            sets = "3",
            reps = "15 min",
            equipment = "Running Shoes",
            imageUrl = "android.resource://com.example.test/${R.drawable.cardio}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_mon2", 
            title = "Push-up Challenge",
            day = "Monday",
            instructions = "Perform push-ups with proper form, keeping body straight",
            sets = "4",
            reps = "12-15",
            equipment = "Exercise Mat",
            imageUrl = "android.resource://com.example.test/${R.drawable.download}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_tue1",
            title = "Yoga Flow",
            day = "Tuesday",
            instructions = "Flow through sun salutations and holding poses",
            sets = "1",
            reps = "30 min",
            equipment = "Yoga Mat",
            imageUrl = "android.resource://com.example.test/${R.drawable.yoga}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_tue2",
            title = "Core Strength",
            day = "Tuesday",
            instructions = "Plank holds and crunch variations for core stability",
            sets = "3",
            reps = "20 reps",
            equipment = "Exercise Mat",
            imageUrl = "android.resource://com.example.test/${R.drawable.core}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_wed1",
            title = "Strength Training",
            day = "Wednesday",
            instructions = "Full body workout with compound movements",
            sets = "4",
            reps = "8-12",
            equipment = "Dumbbells",
            imageUrl = "android.resource://com.example.test/${R.drawable.strength}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_thu1",
            title = "HIIT Session",
            day = "Thursday",
            instructions = "High intensity intervals with short rest periods",
            sets = "5",
            reps = "30 sec work, 15 sec rest",
            equipment = "Timer",
            imageUrl = "android.resource://com.example.test/${R.drawable.hiit}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_thu2",
            title = "Stretching",
            day = "Thursday",
            instructions = "Full body stretching for flexibility and recovery",
            sets = "1",
            reps = "15 min",
            equipment = "Yoga Mat",
            imageUrl = "android.resource://com.example.test/${R.drawable.stretch}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_fri1",
            title = "Leg Day",
            day = "Friday",
            instructions = "Focus on squats, lunges and calf raises",
            sets = "4",
            reps = "12-15",
            equipment = "Dumbbells",
            imageUrl = "android.resource://com.example.test/${R.drawable.leg}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_fri2",
            title = "Upper Body",
            day = "Friday",
            instructions = "Push and pull exercises for upper body strength",
            sets = "3",
            reps = "10-12",
            equipment = "Resistance Bands",
            imageUrl = "android.resource://com.example.test/${R.drawable.arms}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_sat1",
            title = "Outdoor Run",
            day = "Saturday",
            instructions = "Long distance run at moderate pace",
            sets = "1",
            reps = "45 min",
            equipment = "Running Shoes",
            imageUrl = "android.resource://com.example.test/${R.drawable.running}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_sat2",
            title = "Cool Down",
            day = "Saturday",
            instructions = "Light stretching and breathing exercises",
            sets = "1",
            reps = "10 min",
            equipment = "None",
            imageUrl = "android.resource://com.example.test/${R.drawable.cool}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_sun1",
            title = "Active Recovery",
            day = "Sunday",
            instructions = "Light walk or gentle yoga for recovery",
            sets = "1",
            reps = "20 min",
            equipment = "None",
            imageUrl = "android.resource://com.example.test/${R.drawable.walking}",
            isCompleted = false
        ),
        Exercise(
            id = "sample_sun2",
            title = "Meditation",
            day = "Sunday",
            instructions = "Mindfulness and breathing exercises",
            sets = "1",
            reps = "15 min",
            equipment = "Quiet Space",
            imageUrl = "android.resource://com.example.test/${R.drawable.meditation}",
            isCompleted = false
        )
    )
    
    // Combine sample exercises with user-created exercises
    val allExercises = sampleExercises + exercises
    
    // Group exercises by day, with fallback for exercises without a day
    val exercisesByDay = allExercises.groupBy { 
        val day = it.day
        println("DEBUG: Exercise '${it.title}' has day: '$day'")
        if (day.isNullOrBlank()) "Uncategorized" else day
    }
    
    // Debug: Print the grouping result
    println("DEBUG: Exercises grouped by day:")
    exercisesByDay.forEach { (day, dayExercises) ->
        println("  $day: ${dayExercises.size} exercises")
        dayExercises.forEach { ex ->
            println("    - ${ex.title} (day: '${ex.day}')")
        }
    }
    
    // Add "Uncategorized" to week days if there are any uncategorized exercises
    val hasUncategorized = exercisesByDay.containsKey("Uncategorized")
    val weekDays = if (hasUncategorized) {
        listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday", "Uncategorized")
    } else {
        listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "Weekly Workout Plan",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        // Day Selection
        Text(
            text = "Select a Day",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        // Day Chips - using simple Row instead of LazyRow
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            weekDays.forEach { day ->
                FilterChip(
                    onClick = { 
                        selectedDay = day
                    },
                    label = {
                        Text(
                            text = day.substring(0, 3).uppercase(),
                            fontSize = 12.sp,
                            fontWeight = if (selectedDay == day) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    selected = selectedDay == day,
                    modifier = Modifier.height(40.dp)
                )
            }
        }
        
        // Selected Day Header
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0D47A1))
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "$selectedDay Workouts",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${exercisesByDay[selectedDay]?.size ?: 0} exercises planned",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Workouts for Selected Day
        val dayExercises = exercisesByDay[selectedDay] ?: emptyList()
        
        println("DEBUG: UI - Selected day: '$selectedDay'")
        println("DEBUG: UI - Found ${dayExercises.size} exercises to display")
        dayExercises.forEach { ex ->
            println("DEBUG: UI - Displaying: '${ex.title}' (day: '${ex.day}')")
        }
        
        if (dayExercises.isEmpty()) {
            // Empty State
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F7FA))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "No workouts planned for $selectedDay",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Add exercises using the + button",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            // Workout Cards
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                dayExercises.forEach { exercise ->
                    WeeklyWorkoutCard(exercise = exercise)
                }
            }
        }
    }
}

@Composable
fun WeeklyWorkoutCard(exercise: Exercise) {
    var isCompleted by remember { mutableStateOf(exercise.isCompleted) }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .pointerInput(exercise.id) {
                detectTapGestures(
                    onDoubleTap = {
                        // Toggle completion status on double tap
                        isCompleted = !isCompleted
                    },
                    onTap = {
                        // Handle single tap for other actions if needed
                    }
                )
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCompleted) Color(0xFFE8F5E8) else Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Exercise Image
            if (!exercise.imageUrl.isNullOrBlank()) {
                Image(
                    painter = rememberAsyncImagePainter(exercise.imageUrl),
                    contentDescription = exercise.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
            
            // Exercise Title
            Text(
                text = exercise.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = if (isCompleted) Color.Gray else Color.Black
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Exercise Instructions
            Text(
                text = exercise.instructions,
                fontSize = 14.sp,
                color = if (isCompleted) Color.Gray else Color.Gray,
                lineHeight = 20.sp
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Exercise Details Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Sets and Reps
                Column {
                    Text(
                        text = "Sets",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = exercise.sets,
                        fontSize = 14.sp,
                        color = if (isCompleted) Color.Gray else Color.Black,
                        fontWeight = FontWeight.Medium
                    )
                }
                
                // Reps
                Column {
                    Text(
                        text = "Reps/Duration",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = exercise.reps,
                        fontSize = 14.sp,
                        color = if (isCompleted) Color.Gray else Color.Black,
                        fontWeight = FontWeight.Medium
                    )
                }
                
                // Equipment
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "Equipment",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = exercise.equipment,
                        fontSize = 14.sp,
                        color = if (isCompleted) Color.Gray else Color.Black,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Completion Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isCompleted) "Completed " else "Pending",
                    fontSize = 14.sp,
                    color = if (isCompleted) Color(0xFF4CAF50) else Color(0xFFFF9800),
                    fontWeight = FontWeight.SemiBold
                )
                
                // Action Buttons
                Row {
                    IconButton(
                        onClick = { /* Handle edit */ }
                    ) {
                        Icon(
                            imageVector = Icons.Default.FitnessCenter,
                            contentDescription = "Edit Exercise",
                            tint = Color.Gray
                        )
                    }
                }
            }
            
            // Double Tap Hint
            if (!isCompleted) {
                Text(
                    text = "Double tap to mark as complete",
                    fontSize = 11.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}