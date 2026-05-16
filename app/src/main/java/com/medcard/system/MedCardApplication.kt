package com.medcard.system

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate

class MedCardApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val prefs = getSharedPreferences("medcard_prefs", MODE_PRIVATE)
        AppCompatDelegate.setDefaultNightMode(
            when (prefs.getString("theme_mode", "system")) {
                "light" -> AppCompatDelegate.MODE_NIGHT_NO
                "dark"  -> AppCompatDelegate.MODE_NIGHT_YES
                else    -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            }
        )
    }
}