
package com.example.a211766_norizal_lab4

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddStudyTaskScreen(
    onAddTask: (String) -> Unit,
    onViewTasks: () -> Unit,
    onBack: () -> Unit
) {
    var taskInput by remember { mutableStateOf("") }

    val green = Color(0xFF387E68)
    val cream = Color(0xFFFFF9EC)
    val mint = Color(0xFFDBEFD8)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 24.dp,
                bottom = 48.dp
            ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "🌱 Add Study Task",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = green
        )

        Text(
            text = "What would you like to study today?",
            fontSize = 16.sp
        )

        OutlinedTextField(
            value = taskInput,
            onValueChange = { taskInput = it },
            label = { Text("Enter study task") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(16.dp)
        )

        Button(
            onClick = {
                if (taskInput.isNotBlank()) {
                    onAddTask(taskInput.trim())
                    taskInput = ""
                    onViewTasks()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = green,
                contentColor = cream
            )
        ) {
            Text(
                text = "Add Task",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text = "Back",
                fontSize = 16.sp,
                color = green
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "StudySprout | SDG 4: Quality Education",
            fontSize = 12.sp,
            color = green
        )
    }
}
