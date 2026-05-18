package com.example.kreeda_ankana.data.model

data class BookingSlot(
    val id: String = "",
    val teamId: String = "",
    val teamName: String = "",
    val startTime: String = "", // e.g., "16:00"
    val endTime: String = "",   // e.g., "17:00"
    val date: String = "",      // e.g., "2023-10-27"
    val sportType: String = ""
)
