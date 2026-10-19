package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.ChampionsDatabase
import com.example.data.model.ChallengeEntity
import com.example.data.model.MilestoneEntity
import com.example.data.model.SubmissionEntity
import com.example.data.model.TournamentPlayerEntity
import com.example.data.repository.ChampionsRepository
import com.example.ui.screens.UserProfileState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class SortOption(val label: String) {
    REVENUE_DESC("Highest Revenue / MRR"),
    UPVOTES_DESC("Most Upvotes"),
    NEWEST("Recently Submitted")
}

enum class PlayerSortColumn(val label: String) {
    RANK("Rank"),
    NAME("Player Name"),
    TOTAL_SCORE("Total Score")
}

enum class SortOrder {
    ASCENDING,
    DESCENDING
}

enum class TournamentFilter(
    val id: String,
    val title: String,
    val description: String,
    val sortOption: SortOption
) {
    OVERALL("overall", "Overall League", "All qualified tournament entries", SortOption.REVENUE_DESC),
    MRR("mrr", "MRR Champions", "Ranked by highest monthly recurring revenue", SortOption.REVENUE_DESC),
    UPVOTES("upvotes", "Fan Favorites", "Ranked by total community votes", SortOption.UPVOTES_DESC),
    RECENT("recent", "Sprint Speedrun", "Latest submissions in active sprint", SortOption.NEWEST)
}

class ChampionsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ChampionsRepository

    val searchQuery = MutableStateFlow("")
    val selectedCategory = MutableStateFlow("All")
    val selectedSortOption = MutableStateFlow(SortOption.REVENUE_DESC)
    val selectedTournamentFilter = MutableStateFlow(TournamentFilter.OVERALL)
    val selectedSubmission = MutableStateFlow<SubmissionEntity?>(null)
    val userProfile = MutableStateFlow(UserProfileState())
    val showSubmitDialog = MutableStateFlow(false)
    val showMilestoneDialog = MutableStateFlow(false)

    // Live Tournament Leaderboard State
    val selectedPlayerSortColumn = MutableStateFlow(PlayerSortColumn.RANK)
    val playerSortOrder = MutableStateFlow(SortOrder.ASCENDING)
    val selectedDivision = MutableStateFlow("All")
    val playerSearchQuery = MutableStateFlow("")
    val selectedPlayerDetail = MutableStateFlow<TournamentPlayerEntity?>(null)

    val challenges: StateFlow<List<ChallengeEntity>>
    val allSubmissions: StateFlow<List<SubmissionEntity>>
    val filteredSubmissions: StateFlow<List<SubmissionEntity>>
    val milestones: StateFlow<List<MilestoneEntity>>
    val userUpvotesSet: StateFlow<Set<String>>
    val allTournamentPlayers: StateFlow<List<TournamentPlayerEntity>>
    val filteredTournamentPlayers: StateFlow<List<TournamentPlayerEntity>>

    init {
        val database = ChampionsDatabase.getDatabase(application)
        repository = ChampionsRepository(database.dao())

        viewModelScope.launch {
            repository.seedInitialDataIfNeeded()
        }

        challenges = repository.allChallenges.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        allSubmissions = repository.allSubmissions.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        milestones = repository.allMilestones.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        userUpvotesSet = repository.userUpvotes
            .map { list -> list.map { it.submissionId }.toSet() }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptySet()
            )

        allTournamentPlayers = repository.allTournamentPlayers.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        filteredSubmissions = combine(
            allSubmissions,
            searchQuery,
            selectedCategory,
            selectedSortOption
        ) { subs, query, category, sort ->
            subs.filter { item ->
                val matchesQuery = query.isBlank() ||
                        item.title.contains(query, ignoreCase = true) ||
                        item.tagline.contains(query, ignoreCase = true) ||
                        item.teamName.contains(query, ignoreCase = true) ||
                        item.authorName.contains(query, ignoreCase = true) ||
                        item.techStackTags.contains(query, ignoreCase = true)

                val matchesCategory = category == "All" || item.category == category

                matchesQuery && matchesCategory
            }.sortedWith { a, b ->
                when (sort) {
                    SortOption.REVENUE_DESC -> b.revenue.compareTo(a.revenue)
                    SortOption.UPVOTES_DESC -> b.upvotes.compareTo(a.upvotes)
                    SortOption.NEWEST -> b.dateSubmitted.compareTo(a.dateSubmitted)
                }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        filteredTournamentPlayers = combine(
            allTournamentPlayers,
            selectedPlayerSortColumn,
            playerSortOrder,
            selectedDivision,
            playerSearchQuery
        ) { players, sortCol, order, division, query ->
            players.filter { player ->
                val matchesQuery = query.isBlank() ||
                        player.name.contains(query, ignoreCase = true) ||
                        player.teamName.contains(query, ignoreCase = true) ||
                        player.tier.contains(query, ignoreCase = true) ||
                        player.division.contains(query, ignoreCase = true)

                val matchesDivision = division == "All" || player.division.equals(division, ignoreCase = true)

                matchesQuery && matchesDivision
            }.sortedWith { p1, p2 ->
                val comparison = when (sortCol) {
                    PlayerSortColumn.RANK -> p1.rank.compareTo(p2.rank)
                    PlayerSortColumn.NAME -> p1.name.compareTo(p2.name, ignoreCase = true)
                    PlayerSortColumn.TOTAL_SCORE -> p1.totalScore.compareTo(p2.totalScore)
                }
                if (order == SortOrder.ASCENDING) comparison else -comparison
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun onSearchQueryChange(newQuery: String) {
        searchQuery.value = newQuery
    }

    fun onCategorySelect(category: String) {
        selectedCategory.value = category
    }

    fun onSortOptionSelect(sort: SortOption) {
        selectedSortOption.value = sort
    }

    fun onTournamentFilterSelect(filter: TournamentFilter) {
        selectedTournamentFilter.value = filter
        selectedSortOption.value = filter.sortOption
    }

    fun toggleUpvote(submission: SubmissionEntity) {
        viewModelScope.launch {
            val isCurrentlyUpvoted = userUpvotesSet.value.contains(submission.id)
            repository.toggleUpvote(submission, isCurrentlyUpvoted)
        }
    }

    fun submitProject(
        challengeId: String,
        title: String,
        tagline: String,
        description: String,
        teamName: String,
        authorName: String,
        revenue: Double,
        category: String,
        techStackTags: String,
        demoUrl: String
    ) {
        viewModelScope.launch {
            val newSub = SubmissionEntity(
                id = "sub_" + System.currentTimeMillis(),
                challengeId = challengeId,
                title = title.ifBlank { "New Champion App" },
                tagline = tagline.ifBlank { "Innovative Base44 build" },
                description = description.ifBlank { "Built for the Champions Hub challenge." },
                teamName = teamName.ifBlank { "Challenger Team" },
                authorName = authorName.ifBlank { "Anonymous Champ" },
                revenue = revenue,
                upvotes = 1,
                category = category,
                techStackTags = techStackTags.ifBlank { "Base44, Kotlin, AI" },
                demoUrl = if (demoUrl.isBlank() || !demoUrl.startsWith("http")) "https://base44.app" else demoUrl
            )
            repository.addSubmission(newSub)
            showSubmitDialog.value = false
        }
    }

    fun postMilestone(teamName: String, title: String, description: String, mrr: Double, category: String) {
        viewModelScope.launch {
            val milestone = MilestoneEntity(
                teamName = teamName.ifBlank { "Challenger Team" },
                title = title.ifBlank { "New Milestone Logged" },
                description = description.ifBlank { "Great progress made towards the challenge goal!" },
                mrrAmount = mrr,
                category = category
            )
            repository.addMilestone(milestone)
            showMilestoneDialog.value = false
        }
    }

    fun selectSubmission(submission: SubmissionEntity?) {
        selectedSubmission.value = submission
    }

    fun openSubmitDialog() {
        showSubmitDialog.value = true
    }

    fun closeSubmitDialog() {
        showSubmitDialog.value = false
    }

    fun openMilestoneDialog() {
        showMilestoneDialog.value = true
    }

    fun closeMilestoneDialog() {
        showMilestoneDialog.value = false
    }

    fun updateUserProfile(profile: UserProfileState) {
        userProfile.value = profile
    }

    // Live Tournament Table Actions
    fun onTogglePlayerSort(column: PlayerSortColumn) {
        if (selectedPlayerSortColumn.value == column) {
            // Toggle direction
            playerSortOrder.value = if (playerSortOrder.value == SortOrder.ASCENDING) {
                SortOrder.DESCENDING
            } else {
                SortOrder.ASCENDING
            }
        } else {
            selectedPlayerSortColumn.value = column
            // Sensible defaults: Rank -> Ascending, Name -> Ascending, Score -> Descending
            playerSortOrder.value = when (column) {
                PlayerSortColumn.RANK -> SortOrder.ASCENDING
                PlayerSortColumn.NAME -> SortOrder.ASCENDING
                PlayerSortColumn.TOTAL_SCORE -> SortOrder.DESCENDING
            }
        }
    }

    fun onSelectDivision(division: String) {
        selectedDivision.value = division
    }

    fun onPlayerSearchQueryChange(query: String) {
        playerSearchQuery.value = query
    }

    fun selectPlayerDetail(player: TournamentPlayerEntity?) {
        selectedPlayerDetail.value = player
    }

    fun boostPlayerScore(playerId: String, boostDelta: Double = 150.0) {
        viewModelScope.launch {
            repository.boostPlayerScore(playerId, boostDelta)
        }
    }

    fun simulateLiveRound() {
        viewModelScope.launch {
            repository.simulateLiveTournamentRounds()
        }
    }
}
