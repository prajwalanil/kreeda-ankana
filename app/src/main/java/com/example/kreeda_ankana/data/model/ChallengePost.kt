package com.example.kreeda_ankana.data.model

data class ChallengePost(
    val id: String = "",
    val teamId: String = "",
    val teamName: String = "",
    val sportType: String = "",
    val message: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

data class ChallengeReply(
    val id: String = "",
    val postId: String = "",
    val teamId: String = "",
    val teamName: String = "",
    val message: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
