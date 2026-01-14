package com.sambhav.fitlife.navigation

import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.sambhav.fitlife.R
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.sambhav.fitlife.data.Exercise

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExerciseScreen(
    onAddExercise: (Exercise) -> Unit
) {
    val context = LocalContext.current
    var draft by remember { mutableStateOf(ExerciseDraft()) }
    var expanded by remember { mutableStateOf(false) }

    // IMAGE PICKER
    val imagePickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.OpenDocument()
        ) { uri ->
            uri?.let {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
                draft = draft.copy(imageUrl = it.toString())
            }
        }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Add Exercise") }) }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            OutlinedTextField(
                value = draft.title,
                onValueChange = { draft = draft.copy(title = it) },
                label = { Text("Exercise Title") },
                modifier = Modifier.fillMaxWidth()
            )

            /* -------- DAY DROPDOWN -------- */
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    readOnly = true,
                    value = draft.day?.label ?: "",
                    onValueChange = {},
                    label = { Text("Workout Day") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    WeekDay.values().forEach { day ->
                        DropdownMenuItem(
                            text = { Text(day.label) },
                            onClick = {
                                draft = draft.copy(day = day)
                                expanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = draft.instructions,
                onValueChange = { draft = draft.copy(instructions = it) },
                label = { Text("Instructions") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = draft.sets,
                    onValueChange = { draft = draft.copy(sets = it) },
                    label = { Text("Sets") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = draft.reps,
                    onValueChange = { draft = draft.copy(reps = it) },
                    label = { Text("Reps") },
                    modifier = Modifier.weight(1f)
                )
            }

            OutlinedTextField(
                value = draft.equipment,
                onValueChange = { draft = draft.copy(equipment = it) },
                label = { Text("Equipment") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = { imagePickerLauncher.launch(arrayOf("image/*")) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.AddAPhoto, null)
                Spacer(Modifier.width(8.dp))
                Text("Add Image")
            }

            draft.imageUrl?.let { url ->
                Image(
                    painter = rememberAsyncImagePainter(url),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    contentScale = ContentScale.Crop
                )
            }

            /* -------- ADD BUTTON -------- */
            Button(
                onClick = {
                    if (draft.day == null) return@Button

                    onAddExercise(
                        Exercise(
                            title = draft.title,
                            day = draft.day!!.label,
                            instructions = draft.instructions,
                            sets = draft.sets,
                            reps = draft.reps,
                            equipment = draft.equipment,
                            imageUrl = draft.imageUrl,
                            isCompleted = false
                        )
                    )
                    Toast.makeText(context, "Exercise created", Toast.LENGTH_SHORT).show()
                },
                enabled = draft.title.isNotBlank() && draft.day != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Exercise", fontSize = 18.sp)
            }

        }
    }
}
