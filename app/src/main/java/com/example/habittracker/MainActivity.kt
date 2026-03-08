package com.example.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Habit(
    val name: String,
    val completed: Boolean = false
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HabitTrackerApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitTrackerApp() {

    var habits by remember {
        mutableStateOf(
            listOf(
                Habit("Drink Water"),
                Habit("Study 1 Hour"),
                Habit("Exercise"),
                Habit("Read Book"),
                Habit("Practice Coding")
            )
        )
    }

    Scaffold(
        containerColor = Color(0xFFE3F2FD), // light blue background
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Daily Habit Tracker") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF1976D2),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            items(habits) { habit ->

                HabitItem(
                    habit = habit,
                    onCheckedChange = { checked ->

                        habits = habits.map {
                            if (it.name == habit.name)
                                it.copy(completed = checked)
                            else
                                it
                        }

                    }
                )
            }
        }
    }
}

@Composable
fun HabitItem(
    habit: Habit,
    onCheckedChange: (Boolean) -> Unit
) {

    val cardColor =
        if (habit.completed) Color(0xFFC8E6C9)  // green when completed
        else Color.White

    Card(
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = habit.name,
                style = MaterialTheme.typography.titleMedium
            )

            Checkbox(
                checked = habit.completed,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(0xFF4CAF50)
                )
            )
        }
    }
}
