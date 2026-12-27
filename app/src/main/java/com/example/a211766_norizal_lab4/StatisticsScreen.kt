package com.example.a211766_norizal_lab4

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun StatisticsScreen(
    studyViewModel: StudySessionViewModel,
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
            text = "📊 Study Statistics",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Current Study Goal",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(text = session.goal)

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Planned Focus Duration",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(text = "${session.durationMinutes} minutes")
            }
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Session Details")
        }


    }
}