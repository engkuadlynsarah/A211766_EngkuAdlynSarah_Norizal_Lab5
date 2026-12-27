package com.example.a211766_norizal_lab4
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211766_norizal_lab3.ui.theme.AppTheme
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable

private val Green = Color(0xFF387E68)
private val Sage = Color(0xFF8CBF9B)
private val Cream = Color(0xFFFFF9EC)
private val Mint = Color(0xFFDBEFD8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme(darkTheme = false, dynamicColor = false) {
                StudySproutNavigation()
            }
        }
    }
}

@Composable
fun StudySproutHome(
    onStartFocus: () -> Unit,
    onStatisticsClick: () -> Unit,
    onAddTaskClick: () -> Unit,
    studyViewModel: StudySessionViewModel
)
{
    // LAB 2: State management
    var goalInput by remember { mutableStateOf("") }

    val displayedGoal = studyViewModel.studySession.goal

    var isExpanded by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Sage,
                        Color(0xFF5AA58B),
                        Green
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {

            // Top menu and points
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "☰",
                    fontSize = 28.sp,
                    color = Cream
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "✦ 300",
                        fontSize = 19.sp,
                        color = Cream,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.width(15.dp))

                    Text(
                        text = "🌱",
                        fontSize = 28.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "StudySprout",
                fontSize = 29.sp,
                fontWeight = FontWeight.Bold,
                color = Cream
            )

            Spacer(modifier = Modifier.height(12.dp))

            // LAB 3 TASK 3: Expandable Study Session Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpanded = !isExpanded }
                    .animateContentSize(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 4.dp
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isExpanded)
                            "🌿 Study Session  ⌃"
                        else
                            "🌿 Study Session  ⌄",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    if (isExpanded) {
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Focus Duration: 10 minutes",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Set your study goal and stay focused!",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // LAB 2: Dynamic goal display
            // LAB 3 TASK 2: Material 3 Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ) {
                Text(
                    text = "Today's goal: $displayedGoal",
                    fontSize = 16.sp,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Tree illustration
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(
                        id = R.drawable.studysprout_tree
                    ),
                    contentDescription = "Growing plant",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Focus timer (static)
            Text(
                text = "10:00",
                fontSize = 72.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Text(
                text = "FOCUS TIME",
                fontSize = 12.sp,
                color = Mint,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // LAB 2: TextField for user input
            Text(
                text = "What are you studying today?",
                fontSize = 16.sp,
                color = Cream
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = goalInput,
                onValueChange = { goalInput = it },
                label = { Text("Enter study goal") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Cream,
                    unfocusedContainerColor = Cream
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            // LAB 2: Clickable Start Focus button
            Button(
                onClick = {
                    studyViewModel.updateGoal(goalInput)
                    onStartFocus()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(65.dp),
                shape = RoundedCornerShape(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Cream,
                    contentColor = Green
                )
            ) {
                Text(
                    text = "🌱  Start Focus",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            Button(
                onClick = onAddTaskClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Cream,
                    contentColor = Green
                )
            ) {
                Text(
                    text = "📚 My Study Tasks",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bottom navigation
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                NavItem("🌱", "Focus")
                Box(
                    modifier = Modifier.clickable {
                        onStatisticsClick()
                    }
                ) {
                    NavItem("▥", "Statistics")
                }
                NavItem("♧", "Plants")
                NavItem("⚙", "Settings")
            }

            Spacer(modifier = Modifier.height(12.dp))



            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun NavItem(symbol: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = symbol,
            fontSize = 24.sp,
            color = Cream
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = label,
            fontSize = 11.sp,
            color = Cream
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StudySproutPreview() {
    AppTheme(darkTheme = false, dynamicColor = false) {
        StudySproutNavigation()
    }
}