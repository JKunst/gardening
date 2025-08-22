package com.example.gardenreminder.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.gardenreminder.data.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(app: Application) : AndroidViewModel(app) {
    private val db = AppDatabase.get(app)
    private val repo = GardenRepository(app, db.gardenTaskDao())

    val tasks = repo.observeAll().stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun addTask(plant: String, title: String, type: String, dueAt: Long, recurrenceDays: Int?, notes: String?) {
        viewModelScope.launch {
            repo.addTask(GardenTask(plantName = plant, title = title, taskType = type, dueAtEpochMillis = dueAt, recurrenceDays = recurrenceDays, notes = notes))
        }
    }
}
