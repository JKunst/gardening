package com.example.gardenreminder.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gardenreminder.vm.TaskViewModel
import com.example.gardenreminder.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun TaskListScreen(vm: TaskViewModel, onAdd: () -> Unit) {
    val tasks by vm.tasks.collectAsState(emptyList())
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) { Text("+") }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            Text(text = stringResource(id = R.string.upcoming_tasks), style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            if (tasks.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = stringResource(id = R.string.no_tasks))
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(tasks) { t ->
                        ElevatedCard(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp)) {
                                Text("${t.taskType}: ${t.title}", fontWeight = FontWeight.Bold)
                                Text("Plant: ${t.plantName}")
                                val sdf = SimpleDateFormat("EEE, d MMM yyyy", Locale.getDefault())
                                Text("Datum: ${sdf.format(Date(t.dueAtEpochMillis))}")
                                t.recurrenceDays?.let { Text("Herhaling: elke $it dagen") }
                                t.notes?.let { Text("Notities: $it") }
                                if (t.isDone) Text("Voltooid")
                            }
                        }
                    }
                }
            }
        }
    }
}
