package com.sambhav.fitlife.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.sambhav.fitlife.R
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLogin: (String, String) -> Unit,
    onForgetPasswordClicked: () -> Unit,
    onRegisterClicked: () -> Unit,
    loginError: String = ""
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var loginErrorLocal by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF2196F3), Color(0xFF64B5F6))
                )
            )
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .background(Color.White, RoundedCornerShape(24.dp))
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🔹 Original App Icon
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "App Icon",
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Welcome Text
            Text(
                text = "Welcome to",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )


            Spacer(modifier = Modifier.height(4.dp))
            //Text(
              //  text = "to",
              //  fontSize = 16.sp,
               // color = Color.Black
            //)

            Spacer(modifier = Modifier.height(3.dp))

            // 🔹 FitLife Logo Image (replace with your logo)
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "FitLife Logo",
                modifier = Modifier
                    .height(120.dp)   // bigger height
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            )

            // 🔹 Email Field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Password Field
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                textStyle = LocalTextStyle.current.copy(color = Color.Black),
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    val icon = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = icon, contentDescription = "Toggle Password Visibility")
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 🔹 Login Error Message
            if (loginError.isNotEmpty()) {
                Text(
                    text = loginError,
                    color = Color.Red,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            // 🔹 Login Button
            Button(
                onClick = {
                    loginErrorLocal = ""

                    when {
                        email.isBlank() || password.isBlank() -> {
                            loginErrorLocal = "Please enter email and password"
                        }

                        !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                            loginErrorLocal = "Please enter a valid email address"
                        }

                        password.length < 6 -> {
                            loginErrorLocal = "Password must be at least 6 characters"
                        }

                        else -> {
                            // ✅ Only call Firebase login if validation passes
                            onLogin(email, password)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Login", fontSize = 16.sp)
            }


            Spacer(modifier = Modifier.height(12.dp))

            // 🔹 Forgot Password
            TextButton(onClick = { onForgetPasswordClicked() }) {
                Text("Forgot Password?",
                    color = Color(0xFF000000))
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 🔹 Register Navigation
            TextButton(onClick = { onRegisterClicked() }) {
                Text("Register", color = Color.Black)
            }
        }
    }
}
