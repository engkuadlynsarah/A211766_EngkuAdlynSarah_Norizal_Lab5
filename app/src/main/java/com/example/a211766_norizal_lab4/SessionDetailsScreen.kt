package com.example.a211766_norizal_lab4

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight

@Composable
fun SessionDetailsScreen(
    studyViewModel: StudySessionViewModel,
    onStatisticsClick: () -> Unit,
    onBack: () -> Unit
) {
    val session = studyViewModel.studySession

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "🌱 Session Details",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Study Goal: ${session.goal}")
                Spacer(modifier = Modifier.height(12.dp))
                Text("Focus Duration: ${session.durationMinutes} minutes")
            }
        }

        Button(
            onClick = onStatisticsClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Statistics")
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Focus")
        }


    }
}