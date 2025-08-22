package com.example.gardenreminder.notif

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.gardenreminder.data.AppDatabase
import com.example.gardenreminder.data.GardenRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GardenNotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra("taskId", -1)
        if (id == -1) return
        val db = AppDatabase.get(context)
        val repo = GardenRepository(context, db.gardenTaskDao())
        when (intent.action) {
            ACTION_DONE -> CoroutineScope(Dispatchers.IO).launch { repo.markDone(id) }
            ACTION_SNOOZE -> CoroutineScope(Dispatchers.IO).launch { repo.snoozeToTomorrow(id) }
        }
    }
    companion object {
        const val ACTION_DONE = "com.example.gardenreminder.ACTION_DONE"
        const val ACTION_SNOOZE = "com.example.gardenreminder.ACTION_SNOOZE"
    }
}
