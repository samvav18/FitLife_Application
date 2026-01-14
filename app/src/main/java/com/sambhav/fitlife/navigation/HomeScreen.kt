package com.sambhav.fitlife.navigation

import android.util.Log
import android.widget.Toast
import com.sambhav.fitlife.data.Exercise
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import com.sambhav.fitlife.R
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.IntOffset
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

/* ---------- HELPER (NOT COMPOSABLE) ---------- */

/* ---------- HOME SCREEN ---------- */
@Composable
fun StatCard(title: String, value: String) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        modifier = Modifier
            .width(100.dp)
            .height(80.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = title,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun HomeScreen(
    exercises: List<Exercise>,
    onAddExerciseClick: () -> Unit,
    onExerciseCheckedChange: (Exercise) -> Unit,
    onExerciseClick: (Exercise) -> Unit,
    onEditExercise: (Exercise) -> Unit,
    onDeleteExercise: (Exercise) -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    Log.d("HOME_SCREEN", "HomeScreen loaded! Context: $context")
    Log.d("HOME_SCREEN", "Number of exercises: ${exercises.size}")
    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            /* -------- GREETING -------- */
            val calendar = java.util.Calendar.getInstance()
            val dayOfWeek = calendar.getDisplayName(
                java.util.Calendar.DAY_OF_WEEK,
                java.util.Calendar.LONG,
                java.util.Locale.getDefault()
            )
            val dayOfMonth = calendar.get(java.util.Calendar.DAY_OF_MONTH)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Hey Sambhav👋",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = dayOfWeek ?: "",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                        Text(
                            text = dayOfMonth.toString(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F7FA)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    // Plain font text (as you asked)
                    Text(
                        text = "Let’s make today productive 💪",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )

                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StatCard("Workouts", "3")
                        StatCard("Minutes", "45")
                        StatCard("Streak", "5 🔥")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF0D47A1)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Today's Goal 🎯",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Complete at least one workout today",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 14.sp
                    )

                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            /* -------- RECOMMENDED -------- */
            Text(
                text = "🔥 Recommended for you",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            val context = LocalContext.current

            val recommendedExercises = listOf(
                Exercise(
                    id = "rec1",
                    title = "Morning Cardio",
                    day = WeekDay.MONDAY.label,
                    instructions = "Light jogging or brisk walking",
                    sets = "1",
                    reps = "20 min",
                    equipment = "Running Shoes",
                    imageUrl = "android.resource://${context.packageName}/${R.drawable.cardio}"
                ),
                Exercise(
                    id = "rec2",
                    title = "Yoga Stretch",
                    day = WeekDay.WEDNESDAY.label,
                    instructions = "Stretch and breathing exercises",
                    sets = "1",
                    reps = "30 min",
                    equipment = "Yoga Mat",
                    imageUrl = "android.resource://${context.packageName}/${R.drawable.yoga}"
                )
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(recommendedExercises) { exercise ->
                    SquareExerciseCard(exercise)
                }
            }

            Spacer(modifier = Modifier.height(28.dp))


            /* -------- YOUR EXERCISES -------- */
            Text(
                text = "Your Exercises",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (exercises.isEmpty()) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    Icon(
                        Icons.Default.FitnessCenter,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("No exercises yet", fontWeight = FontWeight.SemiBold)
                    Text("Tap + to add your first workout", color = Color.Gray)
                }
            } else {
                exercises.forEach { exercise ->
                    EnhancedUserExerciseCard(
                        exercise = exercise,
                        onExerciseClick = onExerciseClick,
                        onExerciseCheckedChange = onExerciseCheckedChange,
                        onEditExercise = onEditExercise,
                        onDeleteExercise = onDeleteExercise,
                        context = context,
                        coroutineScope = coroutineScope
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }


            Spacer(modifier = Modifier.height(80.dp))
        }

        ExtendedFloatingActionButton(
            onClick = onAddExerciseClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            icon = {
                Icon(Icons.Default.Add, contentDescription = null)
            },
            text = {
                Text("Add Exercise")
            }
        )
    }
}


/* ---------- RECOMMENDED CARD ---------- */
@Composable
fun SquareExerciseCard(exercise: Exercise) {
    Card(
        modifier = Modifier
            .size(120.dp)
            .clickable { },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
    ) {
        Column {

            if (!exercise.imageUrl.isNullOrBlank()) {
                Image(
                    painter = rememberAsyncImagePainter(exercise.imageUrl),
                    contentDescription = exercise.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = exercise.title,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 10.dp)
            )

            Text(
                text = "Sets: ${exercise.sets} • Reps: ${exercise.reps}",
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 10.dp)
            )

            if (exercise.equipment.isNotBlank()) {
                Text(
                    text = exercise.equipment,
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 10.dp)
                )
            }
        }
    }
}

/* -------0-. USER EXERCISE CARD ---------- */
@Composable
fun UserExerciseCard(exercise: Exercise) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth(),
    ) {
        if (!exercise.imageUrl.isNullOrBlank()) {
            Image(
                painter = rememberAsyncImagePainter(exercise.imageUrl),
                contentDescription = exercise.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                contentScale = ContentScale.Crop
            )
        }

        Column(
            modifier = Modifier.padding(14.dp)
        ){
            Text(
                text = exercise.title,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = exercise.instructions,
                fontSize = 13.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Sets: ${exercise.sets} • Reps: ${exercise.reps}",
                fontSize = 12.sp,
                color = Color.Gray
            )

            if (exercise.equipment.isNotBlank()) {
                Text(
                    text = "Equipment: ${exercise.equipment}",
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

/* ---------- ENHANCED USER EXERCISE CARD WITH GESTURES ---------- */
@Composable
fun EnhancedUserExerciseCard(
    exercise: Exercise,
    onExerciseClick: (Exercise) -> Unit,
    onExerciseCheckedChange: (Exercise) -> Unit,
    onEditExercise: (Exercise) -> Unit,
    onDeleteExercise: (Exercise) -> Unit,
    context: android.content.Context,
    coroutineScope: kotlinx.coroutines.CoroutineScope
) {
    var isLongPressed by remember { mutableStateOf(false) }
    var offsetX by remember { mutableStateOf(0f) }
    var isDoubleTapped by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = when {
            isLongPressed -> 0.95f
            isDoubleTapped -> 1.05f
            else -> 1f
        },
        label = "gesture-scale",
        animationSpec = tween(200)
    )
    
    val cardColor = when {
        isDoubleTapped -> Color(0xFFE8F5E8)
        isLongPressed -> Color(0xFFF3E5F5)
        exercise.isCompleted -> Color(0xFFF5F5F5)
        else -> Color.White
    }
    
    val borderColor = when {
        isDoubleTapped -> Color(0xFF4CAF50)
        isLongPressed -> Color(0xFF9C27B0)
        exercise.isCompleted -> Color(0xFFE0E0E0)
        else -> Color(0xFFE0E0E0)
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .offset { IntOffset(offsetX.toInt(), 0) }
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .pointerInput(exercise.id) {
                detectDragGestures(
                    onDragStart = { 
                        offsetX = 0f
                    },
                    onDragEnd = {
                        if (offsetX < -100f) {
                            showDeleteDialog = true
                            offsetX = 0f
                        } else {
                            offsetX = 0f
                        }
                    }
                ) { _, dragAmount ->
                    val newOffset = offsetX + dragAmount.x
                    if (newOffset <= 0f) {
                        offsetX = newOffset
                    }
                }
            }
            .pointerInput(exercise.id) {
                detectTapGestures(
                    onDoubleTap = {
                        val updatedExercise = exercise.copy(isCompleted = !exercise.isCompleted)
                        onExerciseCheckedChange(updatedExercise)
                        isDoubleTapped = true
                        coroutineScope.launch {
                            delay(500)
                            isDoubleTapped = false
                        }
                    },
                    onLongPress = {
                        isLongPressed = true
                        onEditExercise(exercise)
                    },
                    onTap = {
                        onExerciseClick(exercise)
                    }
                )
            },
        colors = CardDefaults.cardColors(
            containerColor = cardColor
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp,
            pressedElevation = 12.dp
        ),
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = borderColor
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Checkbox with custom styling
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Checkbox(
                    checked = exercise.isCompleted,
                    onCheckedChange = { checked ->
                        onExerciseCheckedChange(exercise.copy(isCompleted = checked))
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFF4CAF50),
                        uncheckedColor = Color(0xFF757575)
                    ),
                    modifier = Modifier.size(24.dp)
                )
                
                // Status indicator
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(
                            color = if (exercise.isCompleted) Color(0xFF4CAF50) else Color(0xFFFF9800),
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Main content with image
            Column(modifier = Modifier.weight(1f)) {
                // Image section - improved layout
                if (!exercise.imageUrl.isNullOrBlank()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(
                                model = exercise.imageUrl,
                                onError = { error ->
                                    Log.e("HomeScreen", "Image load error: ${error.result.throwable.message}")
                                }
                            ),
                            contentDescription = exercise.title,
                            modifier = Modifier
                                .fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
                
                // Exercise title with completion styling
                Text(
                    text = exercise.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (exercise.isCompleted) Color.Gray else Color(0xFF212121),
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Instructions with better styling
                Text(
                    text = exercise.instructions,
                    fontSize = 14.sp,
                    color = if (exercise.isCompleted) Color(0xFF9E9E9E) else Color(0xFF616161),
                    maxLines = 2,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Exercise details in chips
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Sets chip
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (exercise.isCompleted) Color(0xFFE0E0E0) else Color(0xFFE3F2FD),
                        modifier = Modifier
                    ) {
                        Text(
                            text = "Sets: ${exercise.sets}",
                            fontSize = 12.sp,
                            color = if (exercise.isCompleted) Color(0xFF757575) else Color(0xFF1976D2),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    
                    // Reps chip
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (exercise.isCompleted) Color(0xFFE0E0E0) else Color(0xFFF3E5F5),
                        modifier = Modifier
                    ) {
                        Text(
                            text = "Reps: ${exercise.reps}",
                            fontSize = 12.sp,
                            color = if (exercise.isCompleted) Color(0xFF757575) else Color(0xFF7B1FA2),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                // Equipment info with icon
                if (exercise.equipment.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.FitnessCenter,
                            contentDescription = null,
                            tint = if (exercise.isCompleted) Color(0xFF9E9E9E) else Color(0xFF757575),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = exercise.equipment,
                            fontSize = 13.sp,
                            color = if (exercise.isCompleted) Color(0xFF9E9E9E) else Color(0xFF757575),
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        
        // Delete indicator when swiping
        if (offsetX < -50f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFFF5252))
                    .padding(16.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        Icons.Default.FitnessCenter,
                        contentDescription = "Delete",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Delete",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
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
                        onDeleteExercise(exercise)
                        Toast.makeText(context, "Exercise deleted", Toast.LENGTH_SHORT).show()
                        showDeleteDialog = false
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