package com.example.gardenreminder.ui

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.gardenreminder.vm.TaskViewModel
import com.example.gardenreminder.R
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(onSaved: () -> Unit, vm: TaskViewModel) {
    var plant by remember { mutableStateOf(TextFieldValue("")) }
    var title by remember { mutableStateOf(TextFieldValue("")) }
    var type by remember { mutableStateOf("Snoeien") }
    var notes by remember { mutableStateOf(TextFieldValue("")) }
    var recurrence by remember { mutableStateOf("") }
    val context = LocalContext.current

    val cal = Calendar.getInstance()
    var dueMillis by remember { mutableStateOf(cal.timeInMillis) }

    val datePicker = DatePickerDialog(
        context,
        { _, y, m, d ->
            val c = Calendar.getInstance()
            c.set(y, m, d, 9, 0, 0)
            dueMillis = c.timeInMillis
        },
        cal.get(Calendar.YEAR),
        cal.get(Calendar.MONTH),
        cal.get(Calendar.DAY_OF_MONTH)
    )

    Column(Modifier.padding(16.dp)) {
        Text(text = context.getString(R.string.add_task_header), style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = plant, onValueChange = { plant = it }, label = { Text(context.getString(R.string.plant_name)) }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text(context.getString(R.string.task_title)) }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = type, onValueChange = { type = it }, label = { Text(context.getString(R.string.task_type_label)) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(8.dp))
        Button(onClick = { datePicker.show() }) { Text(context.getString(R.string.pick_due_date)) }
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = recurrence, onValueChange = { recurrence = it }, label = { Text(context.getString(R.string.recurrence_days)) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text(context.getString(R.string.notes)) }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            val rec = recurrence.toIntOrNull()
            vm.addTask(plant.text.trim(), title.text.trim(), type.trim(), dueMillis, rec, notes.text.trim().ifEmpty { null })
            onSaved()
        }) { Text(context.getString(R.string.save)) }
    }
}
