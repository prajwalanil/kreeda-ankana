package com.example.kreeda_ankana.data.repository

import com.example.kreeda_ankana.data.local.MatchResultDao
import com.example.kreeda_ankana.data.local.TeamDao
import com.example.kreeda_ankana.data.model.*
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class SportsRepository(
    private val teamDao: TeamDao,
    private val matchResultDao: MatchResultDao,
) {
    private val firestore = FirebaseFirestore.getInstance()

    // Team Profile (Local)
    fun getMyTeam() = teamDao.getMyTeam()
    suspend fun saveTeam(team: Team) = teamDao.insertTeam(team)

    // Match Results (Local & Remote sync)
    fun getMatchResults() = matchResultDao.getAllMatchResults()
    suspend fun postMatchResult(result: MatchResult) {
        matchResultDao.insertMatchResult(result)
        // Optionally sync to Firestore
        firestore.collection("match_results").document(result.id).set(result).await()
    }

    // Booking Slots (Remote)
    fun getBookingSlots(date: String): Flow<List<BookingSlot>> = callbackFlow {
        val subscription = firestore.collection("bookings")
            .whereEqualTo("date", date)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val slots = snapshot.toObjects(BookingSlot::class.java)
                    trySend(slots)
                }
            }
        awaitClose { subscription.remove() }
    }

    suspend fun bookSlot(slot: BookingSlot): Result<Unit> {
        return try {
            val existing = firestore.collection("bookings")
                .whereEqualTo("date", slot.date)
                .whereEqualTo("startTime", slot.startTime)
                .get()
                .await()

            if (existing.isEmpty) {
                firestore.collection("bookings").document(slot.id).set(slot).await()
                Result.success(Unit)
            } else {
                Result.failure(Exception("Slot already booked by another team"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Challenges (Remote)
    fun getChallenges(): Flow<List<ChallengePost>> = callbackFlow {
        val subscription = firestore.collection("challenges")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val posts = snapshot.toObjects(ChallengePost::class.java)
                    trySend(posts)
                }
            }
        awaitClose { subscription.remove() }
    }

    suspend fun postChallenge(post: ChallengePost) {
        firestore.collection("challenges").document(post.id).set(post).await()
    }

    fun getReplies(postId: String): Flow<List<ChallengeReply>> = callbackFlow {
        val subscription = firestore.collection("replies")
            .whereEqualTo("postId", postId)
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val replies = snapshot.toObjects(ChallengeReply::class.java)
                    trySend(replies)
                }
            }
        awaitClose { subscription.remove() }
    }

    suspend fun replyToChallenge(reply: ChallengeReply) {
        firestore.collection("replies").document(reply.id).set(reply).await()
    }
}
