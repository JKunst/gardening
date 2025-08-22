package com.example.gardenreminder.data

import android.content.Context
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.gardenreminder.work.GardenReminderWorker
import kotlinx.coroutines.flow.Flow
import java.util.concurrent.TimeUnit

class GardenRepository(private val context: Context, private val dao: GardenTaskDao) {

    fun observeAll(): Flow<List<GardenTask>> = dao.observeAll()

    suspend fun addTask(task: GardenTask) {
        val id = dao.insert(task).toInt()
        scheduleNotification(id, task)
    }

    suspend fun deleteTask(task: GardenTask) = dao.delete(task)

    suspend fun markDone(id: Int) = dao.markDone(id)

    suspend fun snoozeToTomorrow(id: Int) {
        val task = dao.getById(id) ?: return
        val oneDayMs = 24L * 60L * 60L * 1000L
        val newDue = System.currentTimeMillis() + oneDayMs
        dao.updateDue(id, newDue)
        scheduleNotification(id, task.copy(dueAtEpochMillis = newDue))
    }

    fun scheduleNotification(id: Int, task: GardenTask) {
        val delayMillis = task.dueAtEpochMillis - System.currentTimeMillis()
        if (delayMillis <= 0) return
        val data = Data.Builder()
            .putInt("taskId", id)
            .putString("title", task.title)
            .putString("plantName", task.plantName)
            .putString("taskType", task.taskType)
            .build()
        val work = OneTimeWorkRequestBuilder<GardenReminderWorker>()
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .addTag("task_" + id)
            .setInputData(data)
            .build()
        WorkManager.getInstance(context).enqueue(work)
    }
}
