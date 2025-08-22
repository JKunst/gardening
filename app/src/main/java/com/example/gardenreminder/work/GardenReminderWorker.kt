package com.example.gardenreminder.work

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.gardenreminder.R
import com.example.gardenreminder.notif.GardenNotificationReceiver

class GardenReminderWorker(appContext: Context, params: WorkerParameters) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        val id = inputData.getInt("taskId", -1)
        val title = inputData.getString("title") ?: "Taak"
        val plant = inputData.getString("plantName") ?: ""
        val type = inputData.getString("taskType") ?: ""
        val text = "$type: $title voor $plant"

        val doneIntent = Intent(applicationContext, GardenNotificationReceiver::class.java).apply {
            action = GardenNotificationReceiver.ACTION_DONE
            putExtra("taskId", id)
        }
        val snoozeIntent = Intent(applicationContext, GardenNotificationReceiver::class.java).apply {
            action = GardenNotificationReceiver.ACTION_SNOOZE
            putExtra("taskId", id)
        }

        val donePending = PendingIntent.getBroadcast(applicationContext, id, doneIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val snoozePending = PendingIntent.getBroadcast(applicationContext, id + 100000, snoozeIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as android.app.NotificationManager
        val notification = NotificationCompat.Builder(applicationContext, "garden_reminder_channel")
            .setSmallIcon(R.mipmap.ic_launcher_round)
            .setContentTitle(applicationContext.getString(R.string.notif_title))
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .addAction(0, applicationContext.getString(R.string.notif_action_done), donePending)
            .addAction(0, applicationContext.getString(R.string.notif_action_snooze), snoozePending)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        manager.notify((System.currentTimeMillis() % Int.MAX_VALUE).toInt(), notification)
        return Result.success()
    }
}
