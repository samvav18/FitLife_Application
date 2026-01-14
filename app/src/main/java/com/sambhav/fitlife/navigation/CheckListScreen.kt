package com.sambhav.fitlife.navigation

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sambhav.fitlife.data.Exercise

data class EquipmentItem(
    val name: String,
    val category: EquipmentCategory,
    val quantity: Int = 1,
    val isChecked: Boolean = false,
    val gymProvider: String? = null
)

enum class EquipmentCategory(val displayName: String) {
    STRENGTH("Strength Equipment"),
    CARDIO("Cardio Equipment"),
    MATS("Mats & Flooring"),
    ACCESSORIES("Accessories"),
    FREE_WEIGHTS("Free Weights"),
    RECOVERY("Recovery Equipment")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckListScreen(exercises: List<Exercise>) {
    val context = LocalContext.current
    var selectedCategory by remember { mutableStateOf<EquipmentCategory?>(null) }
    var showDelegationDialog by remember { mutableStateOf(false) }
    var delegationMessage by remember { mutableStateOf("") }
    
    // Generate equipment checklist from exercises
    val equipmentList = generateEquipmentChecklist(exercises)
    
    // Filter equipment by selected category
    val filteredEquipment = if (selectedCategory == null) {
        equipmentList
    } else {
        equipmentList.filter { it.category == selectedCategory }
    }
    
    // Track checked items
    var checkedItems by remember { mutableStateOf(setOf<String>()) }
    
    // Group equipment by category
    val equipmentByCategory = equipmentList.groupBy { it.category }
    
    // Generate delegation message
    val generatedDelegationMessage = generateDelegationMessage(equipmentByCategory)
    
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            // Header
            Text(
                text = "Equipment Checklist",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            Text(
                text = "Make it easy for your workout plan",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }
        
        item {
            // Category Filter Chips
            Text(
                text = "Filter by Category",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            // Use LazyRow for horizontal scrolling of category chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                // "All" chip
                item {
                    FilterChip(
                        onClick = { selectedCategory = null },
                        label = { Text("All", fontSize = 12.sp) },
                        selected = selectedCategory == null,
                        modifier = Modifier.height(40.dp)
                    )
                }
                
                // Category chips
                items(EquipmentCategory.values()) { category ->
                    FilterChip(
                        onClick = { selectedCategory = category },
                        label = { Text(category.displayName, fontSize = 12.sp) },
                        selected = selectedCategory == category,
                        modifier = Modifier.height(40.dp)
                    )
                }
            }
        }
        
        item {
            // Summary Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0D47A1))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Equipment Summary",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Total Items: ${equipmentList.size}",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Categories: ${equipmentByCategory.size}",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp
                    )
                }
            }
        }
        
        // Equipment List
        items(filteredEquipment) { equipment ->
            EquipmentChecklistItem(
                equipment = equipment,
                isChecked = equipment.name in checkedItems,
                onCheckedChange = { isChecked ->
                    checkedItems = if (isChecked) {
                        checkedItems + equipment.name
                    } else {
                        checkedItems - equipment.name
                    }
                }
            )
        }
        
        item {
            // Action Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = { /* Export checklist */ },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Share, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Export")
                }
                
                Button(
                    onClick = { showDelegationDialog = true },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Send, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Delegate")
                }
            }
        }
    }
    
    // Delegation Dialog
    if (showDelegationDialog) {
        // Only show checked equipment in delegation message
        val checkedEquipmentList = equipmentList.filter { it.name in checkedItems }
        val checkedEquipmentByCategory = checkedEquipmentList.groupBy { it.category }
        var messageText by remember { mutableStateOf(generateDelegationMessage(checkedEquipmentByCategory)) }
        
        AlertDialog(
            onDismissRequest = { showDelegationDialog = false },
            title = { Text("Delegate Equipment Checklist") },
            text = {
                Column {
                    Text(
                        text = "Send this equipment list to your training partner:",
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    
                    if (checkedEquipmentList.isEmpty()) {
                        Text(
                            text = "No equipment selected. Please check items first.",
                            color = Color.Gray,
                            modifier = Modifier.padding(vertical = 16.dp)
                        )
                    } else {
                        OutlinedTextField(
                            value = messageText,
                            onValueChange = { messageText = it },
                            label = { Text("Message") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            maxLines = 10
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        try {
                            if (messageText.isNotBlank()) {
                                sendDelegationMessage(context, messageText)
                                showDelegationDialog = false
                            }
                        } catch (e: Exception) {
                            android.util.Log.e("CheckListScreen", "Error sending message: ${e.message}")
                            e.printStackTrace()
                        }
                    },
                    enabled = checkedEquipmentList.isNotEmpty()
                ) {
                    Text("Send Message")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDelegationDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun EquipmentChecklistItem(
    equipment: EquipmentItem,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isChecked,
                onCheckedChange = onCheckedChange
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = equipment.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        text = equipment.category.displayName,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                    
                    if (equipment.quantity > 1) {
                        Text(
                            text = " • Qty: ${equipment.quantity}",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
                
                equipment.gymProvider?.let { provider ->
                    Text(
                        text = "Available at: $provider",
                        fontSize = 11.sp,
                        color = Color(0xFF0D47A1),
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
            
            if (equipment.gymProvider != null) {
                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = "Gym Available",
                    tint = Color(0xFF0D47A1),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

fun generateEquipmentChecklist(exercises: List<Exercise>): List<EquipmentItem> {
    // Return comprehensive equipment catalog for all categories
    return getAllEquipmentCatalog()
}

fun getAllEquipmentCatalog(): List<EquipmentItem> {
    return listOf(
        // Strength Equipment
        EquipmentItem("Bench Press", EquipmentCategory.STRENGTH, gymProvider = "PowerHouse Fitness"),
        EquipmentItem("Squat Rack", EquipmentCategory.STRENGTH, gymProvider = "PowerHouse Fitness"),
        EquipmentItem("Cable Machine", EquipmentCategory.STRENGTH, gymProvider = "FitZone Gym"),
        EquipmentItem("Lat Pulldown Machine", EquipmentCategory.STRENGTH, gymProvider = "FitZone Gym"),
        EquipmentItem("Leg Press Machine", EquipmentCategory.STRENGTH, gymProvider = "FitZone Gym"),
        EquipmentItem("Shoulder Press Machine", EquipmentCategory.STRENGTH, gymProvider = "FitZone Gym"),
        EquipmentItem("Chest Fly Machine", EquipmentCategory.STRENGTH, gymProvider = "FitZone Gym"),
        EquipmentItem("Hack Squat Machine", EquipmentCategory.STRENGTH, gymProvider = "FitZone Gym"),
        
        // Cardio Equipment
        EquipmentItem("Treadmill", EquipmentCategory.CARDIO, gymProvider = "FitZone Gym"),
        EquipmentItem("Exercise Bike", EquipmentCategory.CARDIO, gymProvider = "FitZone Gym"),
        EquipmentItem("Elliptical Trainer", EquipmentCategory.CARDIO, gymProvider = "FitZone Gym"),
        EquipmentItem("Rowing Machine", EquipmentCategory.CARDIO, gymProvider = "FitZone Gym"),
        EquipmentItem("Stair Climber", EquipmentCategory.CARDIO, gymProvider = "FitZone Gym"),
        EquipmentItem("Stationary Bike", EquipmentCategory.CARDIO, gymProvider = "FitZone Gym"),
        
        // Free Weights
        EquipmentItem("Dumbbells (5-50 lbs)", EquipmentCategory.FREE_WEIGHTS, gymProvider = "Iron Temple Gym"),
        EquipmentItem("Barbell Set", EquipmentCategory.FREE_WEIGHTS, gymProvider = "PowerHouse Fitness"),
        EquipmentItem("Kettlebells", EquipmentCategory.FREE_WEIGHTS, gymProvider = "Iron Temple Gym"),
        EquipmentItem("Weight Plates", EquipmentCategory.FREE_WEIGHTS, gymProvider = "PowerHouse Fitness"),
        EquipmentItem("EZ Curl Bar", EquipmentCategory.FREE_WEIGHTS, gymProvider = "Iron Temple Gym"),
        EquipmentItem("Trap Bar", EquipmentCategory.FREE_WEIGHTS, gymProvider = "PowerHouse Fitness"),
        EquipmentItem("Medicine Balls", EquipmentCategory.FREE_WEIGHTS, gymProvider = "FitZone Gym"),
        
        // Mats & Flooring
        EquipmentItem("Exercise Mat", EquipmentCategory.MATS),
        EquipmentItem("Yoga Mat", EquipmentCategory.MATS),
        EquipmentItem("Pilates Mat", EquipmentCategory.MATS),
        EquipmentItem("Gym Flooring Tiles", EquipmentCategory.MATS),
        EquipmentItem("Foam Exercise Mat", EquipmentCategory.MATS),
        EquipmentItem("Interlocking Gym Mats", EquipmentCategory.MATS),
        
        // Accessories
        EquipmentItem("Resistance Bands", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Jump Rope", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Exercise Ball", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Foam Roller", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Pull-up Bar", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Push-up Stands", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Ab Wheel", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Battle Ropes", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Agility Ladder", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Box Jumps", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Weightlifting Belt", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Lifting Straps", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Gym Chalk", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Water Bottle", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Gym Towel", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Workout Gloves", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Heart Rate Monitor", EquipmentCategory.ACCESSORIES),
        EquipmentItem("Fitness Tracker", EquipmentCategory.ACCESSORIES),
        
        // Recovery Equipment
        EquipmentItem("Massage Gun", EquipmentCategory.RECOVERY),
        EquipmentItem("Foam Roller", EquipmentCategory.RECOVERY),
        EquipmentItem("Stretching Bands", EquipmentCategory.RECOVERY),
        EquipmentItem("Massage Balls", EquipmentCategory.RECOVERY),
        EquipmentItem("Calf Stretcher", EquipmentCategory.RECOVERY),
        EquipmentItem("Back Stretcher", EquipmentCategory.RECOVERY),
        EquipmentItem("Ice Pack", EquipmentCategory.RECOVERY),
        EquipmentItem("Muscle Roller Stick", EquipmentCategory.RECOVERY)
    )
}

fun categorizeEquipment(equipment: String): EquipmentCategory {
    val lowerEquipment = equipment.lowercase()
    
    return when {
        lowerEquipment.contains("dumbbell") || 
        lowerEquipment.contains("barbell") || 
        lowerEquipment.contains("kettlebell") ||
        lowerEquipment.contains("weight") ||
        lowerEquipment.contains("plates") -> EquipmentCategory.FREE_WEIGHTS
        
        lowerEquipment.contains("bench") ||
        lowerEquipment.contains("rack") ||
        lowerEquipment.contains("machine") ||
        lowerEquipment.contains("cable") -> EquipmentCategory.STRENGTH
        
        lowerEquipment.contains("treadmill") ||
        lowerEquipment.contains("bike") ||
        lowerEquipment.contains("elliptical") ||
        lowerEquipment.contains("rower") -> EquipmentCategory.CARDIO
        
        lowerEquipment.contains("mat") ||
        lowerEquipment.contains("floor") -> EquipmentCategory.MATS
        
        lowerEquipment.contains("resistance") ||
        lowerEquipment.contains("band") ||
        lowerEquipment.contains("rope") ||
        lowerEquipment.contains("ball") ||
        lowerEquipment.contains("foam") -> EquipmentCategory.ACCESSORIES
        
        lowerEquipment.contains("roller") ||
        lowerEquipment.contains("massage") ||
        lowerEquipment.contains("stretch") -> EquipmentCategory.RECOVERY
        
        else -> EquipmentCategory.ACCESSORIES
    }
}

fun getGymProvider(equipment: String): String? {
    val lowerEquipment = equipment.lowercase()
    
    return when {
        lowerEquipment.contains("treadmill") ||
        lowerEquipment.contains("bike") ||
        lowerEquipment.contains("elliptical") ||
        lowerEquipment.contains("rower") ||
        lowerEquipment.contains("cable") ||
        lowerEquipment.contains("machine") -> "FitZone Gym"
        
        lowerEquipment.contains("barbell") ||
        lowerEquipment.contains("rack") ||
        lowerEquipment.contains("bench") -> "PowerHouse Fitness"
        
        lowerEquipment.contains("kettlebell") ||
        lowerEquipment.contains("dumbbell") -> "Iron Temple Gym"
        
        else -> null
    }
}

fun generateDelegationMessage(equipmentByCategory: Map<EquipmentCategory, List<EquipmentItem>>): String {
    val message = StringBuilder()
    message.appendLine("Hey! Could you help bring these equipment for our workout today?")
    message.appendLine()
    
    equipmentByCategory.forEach { (category, items) ->
        message.appendLine("${category.displayName}:")
        items.forEach { item ->
            val quantityText = if (item.quantity > 1) " (${item.quantity})" else ""
            val providerText = item.gymProvider?.let { " - Available at $it" } ?: ""
            message.appendLine("• ${item.name}$quantityText$providerText")
        }
        message.appendLine()
    }
    
    message.appendLine("Let me know if you need any clarification. Thanks!")
    return message.toString()
}

fun sendDelegationMessage(context: Context, message: String) {
    try {
        // Validate inputs
        if (message.isBlank()) {
            android.util.Log.d("CheckListScreen", "Message is blank, not sending")
            return
        }
        
        // Validate context
        if (context == null) {
            android.util.Log.e("CheckListScreen", "Context is null")
            return
        }
        
        android.util.Log.d("CheckListScreen", "Attempting to send message: ${message.take(50)}...")
        
        // Try different approaches for messaging
        var intentStarted = false
        
        // Approach 1: Try SMS URI formats
        val smsUris = listOf("sms:", "smsto:", "mms:")
        for (uri in smsUris) {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = android.net.Uri.parse(uri)
                putExtra("sms_body", message)
            }
            
            if (intent.resolveActivity(context.packageManager) != null) {
                try {
                    context.startActivity(intent)
                    android.util.Log.d("CheckListScreen", "SMS app started with URI: $uri")
                    intentStarted = true
                    break
                } catch (e: Exception) {
                    android.util.Log.w("CheckListScreen", "Failed to start with URI $uri: ${e.message}")
                }
            }
        }
        
        // Approach 2: Try general messaging intent if SMS failed
        if (!intentStarted) {
            val messagingIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, message)
                putExtra(Intent.EXTRA_SUBJECT, "Workout Equipment Checklist")
            }
            
            if (messagingIntent.resolveActivity(context.packageManager) != null) {
                try {
                    // Start directly without chooser to avoid system crash
                    context.startActivity(messagingIntent)
                    android.util.Log.d("CheckListScreen", "Messaging app started directly")
                    intentStarted = true
                } catch (e: Exception) {
                    android.util.Log.w("CheckListScreen", "Failed to start messaging app: ${e.message}")
                }
            }
        }
        
        if (!intentStarted) {
            android.util.Log.w("CheckListScreen", "No messaging app available")
            android.widget.Toast.makeText(context, "No messaging app available", android.widget.Toast.LENGTH_SHORT).show()
        }
        
    } catch (e: SecurityException) {
        android.util.Log.e("CheckListScreen", "Security exception: ${e.message}")
        e.printStackTrace()
        try {
            android.widget.Toast.makeText(context, "Permission denied for SMS", android.widget.Toast.LENGTH_SHORT).show()
        } catch (toastException: Exception) {
            android.util.Log.e("CheckListScreen", "Toast failed in security exception: ${toastException.message}")
        }
    } catch (e: android.content.ActivityNotFoundException) {
        android.util.Log.e("CheckListScreen", "SMS app not found: ${e.message}")
        e.printStackTrace()
        try {
            android.widget.Toast.makeText(context, "SMS app not available", android.widget.Toast.LENGTH_SHORT).show()
        } catch (toastException: Exception) {
            android.util.Log.e("CheckListScreen", "Toast failed in activity not found: ${toastException.message}")
        }
    } catch (e: Exception) {
        android.util.Log.e("CheckListScreen", "Unexpected error in sendDelegationMessage: ${e.message}")
        e.printStackTrace()
        
        // Show user feedback
        try {
            android.widget.Toast.makeText(context, "Unable to send SMS. Please try again.", android.widget.Toast.LENGTH_SHORT).show()
        } catch (toastException: Exception) {
            android.util.Log.e("CheckListScreen", "Even toast failed: ${toastException.message}")
        }
    }
}