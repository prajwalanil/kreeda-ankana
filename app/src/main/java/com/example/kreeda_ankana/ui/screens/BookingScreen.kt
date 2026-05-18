package com.example.kreeda_ankana.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kreeda_ankana.data.model.BookingSlot
import com.example.kreeda_ankana.data.model.Team
import com.example.kreeda_ankana.ui.viewmodel.BookingViewModel

@Composable
fun BookingScreen(viewModel: BookingViewModel, myTeam: Team?) {
    val selectedDate by viewModel.selectedDate.collectAsState()
    val slots by viewModel.bookingSlots.collectAsState()
    val status by viewModel.bookingStatus.collectAsState(initial = null)

    val timeSlots = listOf(
        "06:00" to "07:00", "07:00" to "08:00", "08:00" to "09:00",
        "16:00" to "17:00", "17:00" to "18:00", "18:00" to "19:00",
    )

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(status) {
        status?.onSuccess {
            snackbarHostState.showSnackbar("Booking Successful!")
        }?.onFailure {
            snackbarHostState.showSnackbar(it.message ?: "Error booking slot")
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text(text = "Ground Booking", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(text = "Date: $selectedDate", modifier = Modifier.padding(bottom = 16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(timeSlots) { (start, end) ->
                    val bookedSlot = slots.find { it.startTime == start }
                    SlotItem(
                        startTime = start,
                        endTime = end,
                        bookedBy = bookedSlot?.teamName,
                        onClick = { viewModel.bookSlot(start, end, myTeam) }
                    )
                }
            }
        }
    }
}

@Composable
fun SlotItem(startTime: String, endTime: String, bookedBy: String?, onClick: () -> Unit) {
    val isBooked = bookedBy != null
    Card(
        onClick = onClick,
        enabled = !isBooked,
        colors = CardDefaults.cardColors(
            containerColor = if (isBooked) Color.LightGray else MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "$startTime - $endTime", fontWeight = FontWeight.Bold)
            if (isBooked) {
                Text(text = "Booked by: $bookedBy", fontSize = 12.sp, color = Color.DarkGray)
            } else {
                Text(text = "Available", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
