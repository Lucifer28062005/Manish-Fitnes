package com.example.manishfitness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlin.OptIn
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.manishfitness.ui.theme.ManishFitnessTheme

data class Workout(
    val name: String,
    val minutes: Int,
    val calories: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ManishFitnessTheme {
                FitnessTrackerScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitnessTrackerScreen() {

    var workoutName by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var calories by remember { mutableStateOf("") }

    val workoutList = remember {
        mutableStateListOf<Workout>()
    }

    val totalCalories = workoutList.sumOf { it.calories }
    val totalMinutes = workoutList.sumOf { it.minutes }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Manish Fitness")
                }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            item {

                Text(
                    "Today's Dashboard",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                SummaryCard(
                    "Total Workouts",
                    workoutList.size.toString()
                )

                SummaryCard(
                    "Workout Time",
                    "$totalMinutes min"
                )

                SummaryCard(
                    "Calories Burned",
                    "$totalCalories kcal"
                )

                Spacer(modifier = Modifier.height(20.dp))

                LinearProgressIndicator(
                    progress = { (totalMinutes / 120f).coerceIn(0f,1f) },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(24.dp))

                OutlinedTextField(
                    value = workoutName,
                    onValueChange = { workoutName = it },
                    label = { Text("Workout Name") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = duration,
                    onValueChange = { duration = it },
                    label = { Text("Duration (minutes)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = calories,
                    onValueChange = { calories = it },
                    label = { Text("Calories Burned") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {

                        if (
                            workoutName.isNotBlank() &&
                            duration.isNotBlank() &&
                            calories.isNotBlank()
                        ) {

                            workoutList.add(
                                Workout(
                                    workoutName,
                                    duration.toInt(),
                                    calories.toInt()
                                )
                            )

                            workoutName = ""
                            duration = ""
                            calories = ""
                        }
                    }
                ) {
                    Text("Add Workout")
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "Workout History",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))
            }

            items(workoutList) { workout ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            workout.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text("Duration : ${workout.minutes} min")
                        Text("Calories : ${workout.calories} kcal")
                    }
                }
            }
        }
    }
}

@Composable
fun SummaryCard(title: String, value: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(14.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                title,
                fontWeight = FontWeight.Medium
            )

            Text(
                value,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}