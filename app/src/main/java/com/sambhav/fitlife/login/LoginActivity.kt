package com.sambhav.fitlife.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.sambhav.fitlife.navigation.NavigationActivity
import com.sambhav.fitlife.register.RegisterActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.sambhav.fitlife.login.ui.theme.TestTheme

class LoginActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        auth = FirebaseAuth.getInstance()

        setContent {
            var loginError by remember { mutableStateOf("") }

            TestTheme {
                LoginScreen(
                    onLogin = { email, password ->
                        loginError = "" // Clear previous error

                        auth.signInWithEmailAndPassword(email, password)
                            .addOnSuccessListener {
                                // Login success
                                Toast.makeText(this@LoginActivity, "Login successful", Toast.LENGTH_SHORT).show()
                                startActivity(Intent(this, NavigationActivity::class.java))
                                finish()
                            }
                            .addOnFailureListener { e ->
                                loginError = when (e) {
                                    is FirebaseAuthInvalidCredentialsException -> "Invalid email or password."
                                    is FirebaseAuthInvalidUserException -> "No account found with this email."
                                    else -> e.message ?: "Login failed. Please try again."
                                }
                            }
                    },
                    onForgetPasswordClicked = {
                        // TODO: Forgot password logic
                    },
                    onRegisterClicked = {
                        startActivity(Intent(this, RegisterActivity::class.java))
                        finish()
                    },
                    loginError = loginError
                )
            }
        }
    }
}
