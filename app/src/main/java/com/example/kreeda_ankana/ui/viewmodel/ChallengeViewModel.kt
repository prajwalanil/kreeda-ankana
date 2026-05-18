package com.example.kreeda_ankana.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kreeda_ankana.data.model.ChallengePost
import com.example.kreeda_ankana.data.model.ChallengeReply
import com.example.kreeda_ankana.data.model.Team
import com.example.kreeda_ankana.data.repository.SportsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.*

class ChallengeViewModel(private val repository: SportsRepository) : ViewModel() {
    val challenges: StateFlow<List<ChallengePost>> = repository.getChallenges()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun postChallenge(message: String, myTeam: Team?) {
        if (myTeam == null) return
        viewModelScope.launch {
            val post = ChallengePost(
                id = UUID.randomUUID().toString(),
                teamId = myTeam.id,
                teamName = myTeam.name,
                sportType = myTeam.sportPreference,
                message = message,
            )
            repository.postChallenge(post)
        }
    }

    fun replyToChallenge(postId: String, message: String, myTeam: Team?) {
        if (myTeam == null) return
        viewModelScope.launch {
            val reply = ChallengeReply(
                id = UUID.randomUUID().toString(),
                postId = postId,
                teamId = myTeam.id,
                teamName = myTeam.name,
                message = message
            )
            repository.replyToChallenge(reply)
        }
    }

    fun getReplies(postId: String): StateFlow<List<ChallengeReply>> = repository.getReplies(postId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
