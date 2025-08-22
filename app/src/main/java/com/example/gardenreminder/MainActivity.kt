package com.example.gardenreminder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import com.example.gardenreminder.ui.TaskListScreen
import com.example.gardenreminder.ui.AddTaskScreen
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.gardenreminder.vm.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var showAdd by remember { mutableStateOf(false) }
            val vm = TaskViewModel(application)
            MaterialTheme {
                Scaffold(topBar = { TopAppBar(title = { Text(getString(R.string.app_name)) }) }) { padding ->
                    if (showAdd) {
                        AddTaskScreen(onSaved = { showAdd = false }, vm = vm)
                    } else {
                        TaskListScreen(vm = vm, onAdd = { showAdd = true })
                    }
                }
            }
        }
    }
}
