package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.ChampionsDatabase
import com.example.data.model.ChallengeEntity
import com.example.data.model.MilestoneEntity
import com.example.data.model.SubmissionEntity
import com.example.data.repository.ChampionsRepository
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

class ChampionsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ChampionsRepository

    val searchQuery = MutableStateFlow("")
    val selectedCategory = MutableStateFlow("All")
    val selectedSortOption = MutableStateFlow(SortOption.REVENUE_DESC)
    val selectedSubmission = MutableStateFlow<SubmissionEntity?>(null)
    val showSubmitDialog = MutableStateFlow(false)
    val showMilestoneDialog = MutableStateFlow(false)

    val challenges: StateFlow<List<ChallengeEntity>>
    val allSubmissions: StateFlow<List<SubmissionEntity>>
    val filteredSubmissions: StateFlow<List<SubmissionEntity>>
    val milestones: StateFlow<List<MilestoneEntity>>
    val userUpvotesSet: StateFlow<Set<String>>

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
}
