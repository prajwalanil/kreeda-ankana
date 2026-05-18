package com.example.kreeda_ankana.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kreeda_ankana.data.model.Team
import com.example.kreeda_ankana.data.repository.SportsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfileViewModel(private val repository: SportsRepository) : ViewModel() {
    val myTeam: StateFlow<Team?> = repository.getMyTeam()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun saveProfile(name: String, village: String, captain: String, sport: String, contact: String) {
        viewModelScope.launch {
            val team = Team(
                id = myTeam.value?.id ?: System.currentTimeMillis().toString(),
                name = name,
                village = village,
                captain = captain,
                sportPreference = sport,
                contactNumber = contact
            )
            repository.saveTeam(team)
        }
    }
}
