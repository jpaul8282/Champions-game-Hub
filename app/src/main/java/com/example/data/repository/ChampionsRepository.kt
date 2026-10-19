package com.example.data.repository

import com.example.data.local.ChampionsDao
import com.example.data.model.ChallengeEntity
import com.example.data.model.ChallengeTrackingEntity
import com.example.data.model.MilestoneEntity
import com.example.data.model.SubmissionEntity
import com.example.data.model.TeamMetricEntity
import com.example.data.model.TournamentPlayerEntity
import com.example.data.model.UserUpvoteEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class ChampionsRepository(private val dao: ChampionsDao) {

    val allChallenges: Flow<List<ChallengeEntity>> = dao.getAllChallenges()
    val allSubmissions: Flow<List<SubmissionEntity>> = dao.getAllSubmissions()
    val allMilestones: Flow<List<MilestoneEntity>> = dao.getAllMilestones()
    val userUpvotes: Flow<List<UserUpvoteEntity>> = dao.getUserUpvotes()
    val allTeamMetrics: Flow<List<TeamMetricEntity>> = dao.getAllTeamMetrics()
    val allChallengeTrackings: Flow<List<ChallengeTrackingEntity>> = dao.getAllChallengeTrackings()
    val allTournamentPlayers: Flow<List<TournamentPlayerEntity>> = dao.getAllTournamentPlayers()

    suspend fun seedInitialDataIfNeeded() {
        val existing = dao.getAllChallenges().first()
        if (existing.isEmpty()) {
            val initialChallenges = listOf(
                ChallengeEntity(
                    id = "c1",
                    title = "$0 to $1K Base44 SaaS Challenge",
                    category = "SaaS / Fullstack",
                    description = "Build a profitable full-stack AI app or micro-SaaS using Base44. Achieve $1,000 MRR in 30 days!",
                    targetMetricName = "Target MRR",
                    targetValue = 1000.0,
                    currentValue = 3960.0,
                    deadlineDate = "Aug 31, 2026",
                    prizePool = "$5,000 Cash + Base44 Pro Lifetime",
                    isFeatured = true,
                    status = "ACTIVE"
                ),
                ChallengeEntity(
                    id = "c2",
                    title = "League of Legends Champion Tool Hackathon",
                    category = "Esports & Gaming",
                    description = "Develop ultimate champion stats, roster comparison, and counter-pick assistant apps for MOBA fans.",
                    targetMetricName = "Active Users",
                    targetValue = 5000.0,
                    currentValue = 3420.0,
                    deadlineDate = "Sep 15, 2026",
                    prizePool = "$2,500 + Pro Gaming Setup",
                    isFeatured = false,
                    status = "ACTIVE"
                ),
                ChallengeEntity(
                    id = "c3",
                    title = "AI Agent Mobile Showcase 2026",
                    category = "Artificial Intelligence",
                    description = "Build voice & multimodal AI agents powered by Gemini Flash and Android Jetpack Compose.",
                    targetMetricName = "Upvotes & Reviews",
                    targetValue = 2000.0,
                    currentValue = 1840.0,
                    deadlineDate = "Oct 01, 2026",
                    prizePool = "$3,000 Cloud Credits",
                    isFeatured = false,
                    status = "UPCOMING"
                )
            )
            dao.insertChallenges(initialChallenges)

            val initialSubmissions = listOf(
                SubmissionEntity(
                    id = "s1",
                    challengeId = "c1",
                    title = "PulseAnalytics AI",
                    tagline = "Real-time AI user feedback summarizer for mobile & web apps",
                    description = "PulseAnalytics automatically categorizes user review logs, extracts sentiment trends, and sends weekly digests to Slack and email.",
                    teamName = "Team Apex",
                    authorName = "Alex Rivera",
                    revenue = 1120.0,
                    upvotes = 248,
                    category = "SaaS / Fullstack",
                    techStackTags = "Base44, Kotlin, Stripe, Gemini AI",
                    demoUrl = "https://pulseanalytics.base44.app"
                ),
                SubmissionEntity(
                    id = "s2",
                    challengeId = "c1",
                    title = "DocuCraft Agent",
                    tagline = "Instant document parser & PDF workflow builder",
                    description = "Extract custom tables, invoices, and contracts into structured JSON with zero manual effort using AI document intelligence.",
                    teamName = "BuildStudio",
                    authorName = "Maya Lin",
                    revenue = 940.0,
                    upvotes = 189,
                    category = "SaaS / Fullstack",
                    techStackTags = "Base44, Next.js, Tailwind, Room",
                    demoUrl = "https://docucraft.base44.app"
                ),
                SubmissionEntity(
                    id = "s3",
                    challengeId = "c2",
                    title = "LoL Champion Sync",
                    tagline = "Real-time League of Legends counter-pick & win-rate predictor",
                    description = "Live overlay offering champion tier lists, optimal item builds, counter-picks, and match-up tactics.",
                    teamName = "Rift Legends",
                    authorName = "David Zhao",
                    revenue = 620.0,
                    upvotes = 312,
                    category = "Esports & Gaming",
                    techStackTags = "Jetpack Compose, Riot API, Kotlin",
                    demoUrl = "https://lolchampionsync.base44.app"
                ),
                SubmissionEntity(
                    id = "s4",
                    challengeId = "c1",
                    title = "RangeBook Pro",
                    tagline = "Ballistic target scoring & shot timer for sports enthusiasts",
                    description = "Track precision scoring, windage vectors, ballistics calculations, and community leaderboards.",
                    teamName = "Precision Labs",
                    authorName = "Chris Vance",
                    revenue = 850.0,
                    upvotes = 175,
                    category = "SaaS / Fullstack",
                    techStackTags = "Base44, Stripe, Room DB",
                    demoUrl = "https://rangebookpro.com"
                ),
                SubmissionEntity(
                    id = "s5",
                    challengeId = "c3",
                    title = "OmniVoice Assistant",
                    tagline = "Multimodal offline-first AI companion for Android",
                    description = "Hands-free voice assistant that summarizes screens, dictates responses, and manages daily tasks.",
                    teamName = "Neural Core",
                    authorName = "Elena Rostova",
                    revenue = 430.0,
                    upvotes = 142,
                    category = "Artificial Intelligence",
                    techStackTags = "Gemini API, Jetpack Compose",
                    demoUrl = "https://omnivoice.base44.app"
                )
            )
            for (sub in initialSubmissions) {
                dao.insertSubmission(sub)
            }

            val initialMilestones = listOf(
                MilestoneEntity(
                    teamName = "Team Apex",
                    title = "Crossed $1,000 MRR Goal! 🎉",
                    description = "First team to officially pass the $1,000 MRR target in the $0 to $1K Base44 Challenge!",
                    mrrAmount = 1120.0,
                    category = "Milestone"
                ),
                MilestoneEntity(
                    teamName = "BuildStudio",
                    title = "Closed 3 Enterprise Contracts 💼",
                    description = "DocuCraft Agent secured annual subscriptions with 3 mid-market design agencies.",
                    mrrAmount = 940.0,
                    category = "Revenue"
                ),
                MilestoneEntity(
                    teamName = "Rift Legends",
                    title = "Reached 300+ Upvotes ⭐",
                    description = "LoL Champion Sync app featured on League of Legends community frontpage!",
                    mrrAmount = 620.0,
                    category = "Community"
                ),
                MilestoneEntity(
                    teamName = "Precision Labs",
                    title = "Released RangeBook Pro v2.0 🎯",
                    description = "Added Bluetooth shot-timer hardware syncing and enhanced team analytics.",
                    mrrAmount = 850.0,
                    category = "Update"
                )
            )
            for (m in initialMilestones) {
                dao.insertMilestone(m)
            }

            // Seed Team Metrics
            val initialTeamMetrics = listOf(
                TeamMetricEntity(
                    teamName = "Team Apex",
                    totalMrr = 1120.0,
                    activeUsers = 1420,
                    winRatePercentage = 88.5,
                    completedChallenges = 4,
                    totalPoints = 1250,
                    currentStreakDays = 14,
                    ranking = 1,
                    primaryCategory = "SaaS / Fullstack"
                ),
                TeamMetricEntity(
                    teamName = "BuildStudio",
                    totalMrr = 940.0,
                    activeUsers = 980,
                    winRatePercentage = 75.0,
                    completedChallenges = 3,
                    totalPoints = 980,
                    currentStreakDays = 9,
                    ranking = 2,
                    primaryCategory = "SaaS / Fullstack"
                ),
                TeamMetricEntity(
                    teamName = "Precision Labs",
                    totalMrr = 850.0,
                    activeUsers = 760,
                    winRatePercentage = 70.0,
                    completedChallenges = 2,
                    totalPoints = 810,
                    currentStreakDays = 6,
                    ranking = 3,
                    primaryCategory = "SaaS / Fullstack"
                ),
                TeamMetricEntity(
                    teamName = "Rift Legends",
                    totalMrr = 620.0,
                    activeUsers = 3420,
                    winRatePercentage = 92.0,
                    completedChallenges = 5,
                    totalPoints = 1100,
                    currentStreakDays = 21,
                    ranking = 4,
                    primaryCategory = "Esports & Gaming"
                )
            )
            dao.insertTeamMetrics(initialTeamMetrics)

            // Seed Challenge Trackings
            val initialTrackings = listOf(
                ChallengeTrackingEntity(
                    trackingId = "tr_1",
                    challengeId = "c1",
                    teamName = "Team Apex",
                    currentScore = 1120.0,
                    targetScore = 1000.0,
                    status = "COMPLETED"
                ),
                ChallengeTrackingEntity(
                    trackingId = "tr_2",
                    challengeId = "c1",
                    teamName = "BuildStudio",
                    currentScore = 940.0,
                    targetScore = 1000.0,
                    status = "IN_PROGRESS"
                ),
                ChallengeTrackingEntity(
                    trackingId = "tr_3",
                    challengeId = "c2",
                    teamName = "Rift Legends",
                    currentScore = 3420.0,
                    targetScore = 5000.0,
                    status = "IN_PROGRESS"
                )
            )
            dao.insertChallengeTrackings(initialTrackings)

            // Seed Live Tournament Leaderboard Players
            val initialPlayers = listOf(
                TournamentPlayerEntity(
                    id = "p1",
                    rank = 1,
                    name = "Alex 'Apex' Rivera",
                    teamName = "Team Apex",
                    avatarEmblem = "👑",
                    totalScore = 9850.0,
                    matchesPlayed = 18,
                    winRate = 94.4,
                    division = "SaaS Speedrun",
                    tier = "Challenger",
                    status = "LIVE",
                    scoreDelta = 320.0,
                    countryCode = "US"
                ),
                TournamentPlayerEntity(
                    id = "p2",
                    rank = 2,
                    name = "David 'Phantom' Zhao",
                    teamName = "Rift Legends",
                    avatarEmblem = "🎮",
                    totalScore = 9420.0,
                    matchesPlayed = 20,
                    winRate = 90.0,
                    division = "Esports Gaming",
                    tier = "Challenger",
                    status = "LIVE",
                    scoreDelta = 280.0,
                    countryCode = "CA"
                ),
                TournamentPlayerEntity(
                    id = "p3",
                    rank = 3,
                    name = "Maya 'DocuAI' Lin",
                    teamName = "BuildStudio",
                    avatarEmblem = "🤖",
                    totalScore = 8910.0,
                    matchesPlayed = 16,
                    winRate = 87.5,
                    division = "AI Multimodal",
                    tier = "Grandmaster",
                    status = "ONLINE",
                    scoreDelta = 190.0,
                    countryCode = "SG"
                ),
                TournamentPlayerEntity(
                    id = "p4",
                    rank = 4,
                    name = "Elena 'Neural' Rostova",
                    teamName = "Neural Core",
                    avatarEmblem = "⚡",
                    totalScore = 8340.0,
                    matchesPlayed = 14,
                    winRate = 85.7,
                    division = "AI Multimodal",
                    tier = "Grandmaster",
                    status = "LIVE",
                    scoreDelta = 240.0,
                    countryCode = "DE"
                ),
                TournamentPlayerEntity(
                    id = "p5",
                    rank = 5,
                    name = "Chris 'Bullseye' Vance",
                    teamName = "Precision Labs",
                    avatarEmblem = "🎯",
                    totalScore = 7890.0,
                    matchesPlayed = 15,
                    winRate = 80.0,
                    division = "SaaS Speedrun",
                    tier = "Diamond",
                    status = "ONLINE",
                    scoreDelta = 150.0,
                    countryCode = "US"
                ),
                TournamentPlayerEntity(
                    id = "p6",
                    rank = 6,
                    name = "Marcus 'Velo' Thorne",
                    teamName = "HyperDrive Mobile",
                    avatarEmblem = "📱",
                    totalScore = 7450.0,
                    matchesPlayed = 12,
                    winRate = 83.3,
                    division = "Mobile Sprint",
                    tier = "Diamond",
                    status = "LIVE",
                    scoreDelta = 310.0,
                    countryCode = "GB"
                ),
                TournamentPlayerEntity(
                    id = "p7",
                    rank = 7,
                    name = "Sophia 'Neon' Valente",
                    teamName = "Quantum Guild",
                    avatarEmblem = "🛡️",
                    totalScore = 7120.0,
                    matchesPlayed = 17,
                    winRate = 76.5,
                    division = "Esports Gaming",
                    tier = "Diamond",
                    status = "ONLINE",
                    scoreDelta = 110.0,
                    countryCode = "BR"
                ),
                TournamentPlayerEntity(
                    id = "p8",
                    rank = 8,
                    name = "Viktor 'Krypton' Krum",
                    teamName = "FlowState",
                    avatarEmblem = "🚀",
                    totalScore = 6780.0,
                    matchesPlayed = 11,
                    winRate = 72.7,
                    division = "Mobile Sprint",
                    tier = "Master",
                    status = "RESTING",
                    scoreDelta = 90.0,
                    countryCode = "BG"
                ),
                TournamentPlayerEntity(
                    id = "p9",
                    rank = 9,
                    name = "Liam 'Hydra' O'Connor",
                    teamName = "Apex Studio",
                    avatarEmblem = "🔥",
                    totalScore = 6430.0,
                    matchesPlayed = 10,
                    winRate = 70.0,
                    division = "SaaS Speedrun",
                    tier = "Master",
                    status = "ONLINE",
                    scoreDelta = 130.0,
                    countryCode = "IE"
                ),
                TournamentPlayerEntity(
                    id = "p10",
                    rank = 10,
                    name = "Zoe 'Cipher' Takahashi",
                    teamName = "Nexus Logic",
                    avatarEmblem = "✨",
                    totalScore = 6150.0,
                    matchesPlayed = 9,
                    winRate = 77.8,
                    division = "AI Multimodal",
                    tier = "Elite",
                    status = "LIVE",
                    scoreDelta = 210.0,
                    countryCode = "JP"
                )
            )
            dao.insertTournamentPlayers(initialPlayers)
        }
    }

    suspend fun toggleUpvote(submission: SubmissionEntity, isCurrentlyUpvoted: Boolean) {
        if (isCurrentlyUpvoted) {
            dao.deleteUpvote(submission.id)
            dao.updateSubmission(submission.copy(upvotes = (submission.upvotes - 1).coerceAtLeast(0)))
        } else {
            dao.insertUpvote(UserUpvoteEntity(submissionId = submission.id))
            dao.updateSubmission(submission.copy(upvotes = submission.upvotes + 1))
        }
    }

    suspend fun addSubmission(submission: SubmissionEntity) {
        dao.insertSubmission(submission)
        // Add milestone for new submission
        dao.insertMilestone(
            MilestoneEntity(
                teamName = submission.teamName,
                title = "Submitted '${submission.title}' 🚀",
                description = "${submission.authorName} entered '${submission.title}' into the Champions Hub!",
                mrrAmount = submission.revenue,
                category = "New Build"
            )
        )
    }

    suspend fun addMilestone(milestone: MilestoneEntity) {
        dao.insertMilestone(milestone)
    }

    suspend fun saveTeamMetric(metric: TeamMetricEntity) {
        dao.insertTeamMetric(metric)
    }

    suspend fun saveChallengeTracking(tracking: ChallengeTrackingEntity) {
        dao.insertChallengeTracking(tracking)
    }

    suspend fun saveTournamentPlayer(player: TournamentPlayerEntity) {
        dao.insertTournamentPlayer(player)
    }

    suspend fun boostPlayerScore(playerId: String, boostDelta: Double) {
        val player = dao.getTournamentPlayerById(playerId) ?: return
        val newScore = player.totalScore + boostDelta
        dao.updatePlayerScore(playerId, newScore, boostDelta)
    }

    suspend fun simulateLiveTournamentRounds() {
        val players = dao.getAllTournamentPlayers().first()
        if (players.isEmpty()) return

        // Pick 2-3 random players and add random delta points (50..350 pts)
        val selected = players.shuffled().take(3)
        for (p in selected) {
            val delta = (50..350).random().toDouble()
            val newScore = p.totalScore + delta
            dao.updatePlayerScore(p.id, newScore, delta)
        }

        // Recompute ranks based on new scores
        val updatedList = dao.getAllTournamentPlayers().first().sortedByDescending { it.totalScore }
        val reRanked = updatedList.mapIndexed { index, item ->
            item.copy(rank = index + 1)
        }
        dao.insertTournamentPlayers(reRanked)
    }
}

