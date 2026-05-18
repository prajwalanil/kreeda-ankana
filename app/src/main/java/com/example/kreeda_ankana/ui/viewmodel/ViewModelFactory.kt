package com.example.kreeda_ankana.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.kreeda_ankana.data.repository.SportsRepository

class ViewModelFactory(private val repository: SportsRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(ProfileViewModel::class.java) -> ProfileViewModel(repository) as T
            modelClass.isAssignableFrom(BookingViewModel::class.java) -> BookingViewModel(repository) as T
            modelClass.isAssignableFrom(ChallengeViewModel::class.java) -> ChallengeViewModel(repository) as T
            modelClass.isAssignableFrom(ScoreWallViewModel::class.java) -> ScoreWallViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
