package com.example.kreeda_ankana.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "match_results")
data class MatchResult(
    @PrimaryKey val id: String = "",
    val teamA: String = "",
    val teamB: String = "",
    val scoreA: Int = 0,
    val scoreB: Int = 0,
    val winner: String = "",
    val sportType: String = "",
    val date: String = ""
)
