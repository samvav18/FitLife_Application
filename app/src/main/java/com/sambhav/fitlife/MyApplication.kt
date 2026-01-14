package com.sambhav.fitlife

import android.app.Application
import com.google.firebase.FirebaseApp
import android.util.Log

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        try {
            FirebaseApp.initializeApp(this)
            Log.d("FIREBASE", "Firebase initialized")
        } catch (e: Exception) {
            Log.e("FIREBASE", "Init failed", e)
        }
    }
}
