package com.example.kreeda_ankana.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.kreeda_ankana.data.model.MatchResult
import kotlinx.coroutines.flow.Flow

@Dao
interface MatchResultDao {
    @Query("SELECT * FROM match_results ORDER BY date DESC")
    fun getAllMatchResults(): Flow<List<MatchResult>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMatchResult(result: MatchResult)
}
