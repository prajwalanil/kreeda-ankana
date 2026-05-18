package com.example.kreeda_ankana.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "teams")
data class Team(
    @PrimaryKey val id: String = "",
    val name: String = "",
    val village: String = "",
    val captain: String = "",
    val sportPreference: String = "",
    val contactNumber: String = ""
)
