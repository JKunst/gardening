package com.example.gardenreminder

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.example.gardenreminder.data.AppDatabase
import com.example.gardenreminder.data.GardenRepository
import com.example.gardenreminder.data.PlantSchedule

class GardenApp : Application() {
    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "garden_reminder_channel",
                "Tuin Herinneringen",
                NotificationManager.IMPORTANCE_HIGH
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        // Seed predefined tasks once
        val prefs = getSharedPreferences("garden_prefs", MODE_PRIVATE)
        val seeded = prefs.getBoolean("seeded", false)
        if (!seeded) {
            val db = AppDatabase.get(this)
            val repo = GardenRepository(this, db.gardenTaskDao())
            val predefined = PlantSchedule.getPredefinedTasks()
            Thread {
                predefined.forEach { task ->
                    // Using repository path ensures notifications are scheduled
                    repo.addTask(task)
                }
                prefs.edit().putBoolean("seeded", true).apply()
            }.start()
        }
    }
}
