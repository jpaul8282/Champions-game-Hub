package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.ChallengeEntity
import com.example.data.model.ChallengeTrackingEntity
import com.example.data.model.MilestoneEntity
import com.example.data.model.SubmissionEntity
import com.example.data.model.TeamMetricEntity
import com.example.data.model.TournamentPlayerEntity
import com.example.data.model.UserUpvoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChampionsDao {
    // Challenges
    @Query("SELECT * FROM challenges")
    fun getAllChallenges(): Flow<List<ChallengeEntity>>

    @Query("SELECT * FROM challenges WHERE id = :id")
    suspend fun getChallengeById(id: String): ChallengeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenges(challenges: List<ChallengeEntity>)

    // Challenge Tracking
    @Query("SELECT * FROM challenge_tracking ORDER BY lastUpdated DESC")
    fun getAllChallengeTrackings(): Flow<List<ChallengeTrackingEntity>>

    @Query("SELECT * FROM challenge_tracking WHERE challengeId = :challengeId")
    fun getTrackingsForChallenge(challengeId: String): Flow<List<ChallengeTrackingEntity>>

    @Query("SELECT * FROM challenge_tracking WHERE teamName = :teamName")
    fun getTrackingsForTeam(teamName: String): Flow<List<ChallengeTrackingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallengeTracking(tracking: ChallengeTrackingEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallengeTrackings(trackings: List<ChallengeTrackingEntity>)

    @Update
    suspend fun updateChallengeTracking(tracking: ChallengeTrackingEntity)

    @Query("DELETE FROM challenge_tracking WHERE trackingId = :trackingId")
    suspend fun deleteChallengeTracking(trackingId: String)

    // Team Metrics
    @Query("SELECT * FROM team_metrics ORDER BY totalMrr DESC, totalPoints DESC")
    fun getAllTeamMetrics(): Flow<List<TeamMetricEntity>>

    @Query("SELECT * FROM team_metrics WHERE teamName = :teamName")
    suspend fun getTeamMetricByName(teamName: String): TeamMetricEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTeamMetric(metric: TeamMetricEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTeamMetrics(metrics: List<TeamMetricEntity>)

    @Update
    suspend fun updateTeamMetric(metric: TeamMetricEntity)

    @Query("DELETE FROM team_metrics WHERE teamName = :teamName")
    suspend fun deleteTeamMetric(teamName: String)

    // Submissions
    @Query("SELECT * FROM submissions ORDER BY revenue DESC, upvotes DESC")
    fun getAllSubmissions(): Flow<List<SubmissionEntity>>

    @Query("SELECT * FROM submissions WHERE challengeId = :challengeId ORDER BY revenue DESC, upvotes DESC")
    fun getSubmissionsForChallenge(challengeId: String): Flow<List<SubmissionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubmission(submission: SubmissionEntity)

    @Update
    suspend fun updateSubmission(submission: SubmissionEntity)

    // Milestones
    @Query("SELECT * FROM milestones ORDER BY timestamp DESC")
    fun getAllMilestones(): Flow<List<MilestoneEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMilestone(milestone: MilestoneEntity)

    // User Upvotes
    @Query("SELECT * FROM user_upvotes")
    fun getUserUpvotes(): Flow<List<UserUpvoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUpvote(upvote: UserUpvoteEntity)

    @Query("DELETE FROM user_upvotes WHERE submissionId = :submissionId")
    suspend fun deleteUpvote(submissionId: String)

    // Tournament Players (Live Tournament Leaderboard)
    @Query("SELECT * FROM tournament_players ORDER BY rank ASC, totalScore DESC")
    fun getAllTournamentPlayers(): Flow<List<TournamentPlayerEntity>>

    @Query("SELECT * FROM tournament_players WHERE division = :division ORDER BY rank ASC, totalScore DESC")
    fun getTournamentPlayersByDivision(division: String): Flow<List<TournamentPlayerEntity>>

    @Query("SELECT * FROM tournament_players WHERE id = :id")
    suspend fun getTournamentPlayerById(id: String): TournamentPlayerEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTournamentPlayer(player: TournamentPlayerEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTournamentPlayers(players: List<TournamentPlayerEntity>)

    @Update
    suspend fun updateTournamentPlayer(player: TournamentPlayerEntity)

    @Query("UPDATE tournament_players SET totalScore = :newScore, scoreDelta = :delta, lastUpdated = :timestamp WHERE id = :id")
    suspend fun updatePlayerScore(id: String, newScore: Double, delta: Double, timestamp: Long = System.currentTimeMillis())

    @Query("DELETE FROM tournament_players WHERE id = :id")
    suspend fun deleteTournamentPlayer(id: String)
}

