package com.example.kreeda_ankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onNavigateToBooking: () -> Unit, onNavigateToChallenges: () -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Text(
                text = "KREEDA ANKANA",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(text = "Village Sports Hub", fontSize = 16.sp, color = Color.Gray)
        }

        item {
            DashboardCard(
                title = "Book a Ground",
                description = "Reserve a slot for your team",
                buttonText = "Book Now",
                onClick = onNavigateToBooking
            )
        }

        item {
            DashboardCard(
                title = "Challenges",
                description = "Find opponents or post a match request",
                buttonText = "View Board",
                onClick = onNavigateToChallenges
            )
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = MaterialTheme.shapes.medium
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Quick Stats", fontWeight = FontWeight.Bold)
                    Text(text = "Matches played: 12")
                    Text(text = "Open Challenges: 5")
                }
            }
        }
    }
}

@Composable
fun DashboardCard(title: String, description: String, buttonText: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(text = description, modifier = Modifier.padding(vertical = 8.dp))
            Button(onClick = onClick, modifier = Modifier.align(Alignment.End)) {
                Text(text = buttonText)
            }
        }
    }
}
