package com.sambhav.fitlife.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import android.widget.Toast
import androidx.compose.ui.graphics.Color
import com.sambhav.fitlife.R
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.app.Activity
import kotlin.jvm.java
import android.content.Intent
import com.sambhav.fitlife.login.LoginActivity


@Composable
fun ProfileScreen(navController: androidx.navigation.NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(32.dp))

        // 🔹 Profile Image
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Profile Image",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Name
        Text(
            text = "Sambhav Pradhanang",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(4.dp))

        // 🔹 Email
        Text(
            text = "sambhavpradhanang18@gmail.com",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 🔹 Options
        ProfileOption(title = "Change Name")
        ProfileOption(title = "Change Phone Number")
        ProfileOption(title = "Change Email")
        ProfileOption(title = "Change Full Name")
        ProfileOption(title = "Change Password")

        Spacer(modifier = Modifier.weight(1f))

        // 🔹 Logout Button (UI only)
        Button(
            onClick = {
                val context = navController.context

                Toast.makeText(
                    context,
                    "Logout successful",
                    Toast.LENGTH_SHORT
                ).show()
                val intent = Intent(context, LoginActivity::class.java)

                intent.flags =
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                context.startActivity(intent)

                (context as Activity).finish()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Log Out", color = Color.White)
        }


    }
}
@Composable
fun ProfileOption(title: String) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { }
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = title, fontSize = 16.sp)
            Text(text = ">", fontSize = 18.sp, color = Color.Gray)
        }
        Divider()
    }
}

