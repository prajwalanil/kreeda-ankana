package com.example.kreeda_ankana.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kreeda_ankana.data.model.MatchResult
import com.example.kreeda_ankana.data.repository.SportsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class ScoreWallViewModel(private val repository: SportsRepository) : ViewModel() {
    val results: StateFlow<List<MatchResult>> = repository.getMatchResults()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun postResult(teamA: String, teamB: String, scoreA: Int, scoreB: Int, sport: String, winner: String) {
        viewModelScope.launch {
            val result = MatchResult(
                id = UUID.randomUUID().toString(),
                teamA = teamA,
                teamB = teamB,
                scoreA = scoreA,
                scoreB = scoreB,
                winner = winner,
                sportType = sport,
                date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
            )
            repository.postMatchResult(result)
        }
    }
}
