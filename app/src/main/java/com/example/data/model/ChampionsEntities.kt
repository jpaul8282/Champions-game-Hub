package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "challenges")
data class ChallengeEntity(
    @PrimaryKey val id: String,
    val title: String,
    val category: String,
    val description: String,
    val targetMetricName: String,
    val targetValue: Double,
    val currentValue: Double,
    val deadlineDate: String,
    val prizePool: String,
    val isFeatured: Boolean = false,
    val status: String = "ACTIVE" // ACTIVE, UPCOMING, COMPLETED
)

@Entity(tableName = "team_metrics")
data class TeamMetricEntity(
    @PrimaryKey val teamName: String,
    val totalMrr: Double,
    val activeUsers: Int,
    val winRatePercentage: Double,
    val completedChallenges: Int,
    val totalPoints: Int,
    val currentStreakDays: Int,
    val ranking: Int,
    val primaryCategory: String,
    val lastUpdatedTimestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "challenge_tracking")
data class ChallengeTrackingEntity(
    @PrimaryKey val trackingId: String,
    val challengeId: String,
    val teamName: String,
    val currentScore: Double,
    val targetScore: Double,
    val status: String = "IN_PROGRESS", // IN_PROGRESS, COMPLETED, PAUSED
    val startDate: Long = System.currentTimeMillis(),
    val lastUpdated: Long = System.currentTimeMillis()
)

@Entity(tableName = "submissions")
data class SubmissionEntity(
    @PrimaryKey val id: String,
    val challengeId: String,
    val title: String,
    val tagline: String,
    val description: String,
    val teamName: String,
    val authorName: String,
    val revenue: Double,
    val upvotes: Int,
    val category: String,
    val techStackTags: String, // Comma-separated tags
    val demoUrl: String,
    val dateSubmitted: Long = System.currentTimeMillis(),
    val isVerified: Boolean = true
)

@Entity(tableName = "milestones")
data class MilestoneEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val teamName: String,
    val title: String,
    val description: String,
    val timestamp: Long = System.currentTimeMillis(),
    val mrrAmount: Double,
    val category: String
)

@Entity(tableName = "user_upvotes")
data class UserUpvoteEntity(
    @PrimaryKey val submissionId: String
)

@Entity(tableName = "tournament_players")
data class TournamentPlayerEntity(
    @PrimaryKey val id: String,
    val rank: Int,
    val name: String,
    val teamName: String,
    val avatarEmblem: String = "⚡",
    val totalScore: Double,
    val matchesPlayed: Int = 12,
    val winRate: Double = 82.5,
    val division: String = "SaaS Speedrun", // SaaS Speedrun, Esports Gaming, AI Multimodal, Mobile Sprint
    val tier: String = "Grandmaster", // Challenger, Grandmaster, Diamond, Master, Elite
    val status: String = "LIVE", // LIVE, IN MATCH, ONLINE, COMPLETED
    val scoreDelta: Double = 0.0, // Delta from latest round
    val countryCode: String = "US",
    val lastUpdated: Long = System.currentTimeMillis()
)

