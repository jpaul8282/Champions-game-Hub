package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.ChallengeEntity
import com.example.ui.navigation.AppTab
import com.example.ui.screens.AccountSettingsScreen
import com.example.ui.screens.ActivityFeedScreen
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.ChallengesScreen
import com.example.ui.screens.LeaderboardScreen
import com.example.ui.screens.LogMilestoneDialog
import com.example.ui.screens.ProjectDetailScreen
import com.example.ui.screens.ShowcaseScreen
import com.example.ui.screens.SubmitProjectDialog
import com.example.ui.theme.ChampionsHubTheme
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.GoldSecondary
import com.example.ui.viewmodel.ChampionsViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ChampionsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ChampionsHubTheme(darkTheme = true) {
                ChampionsHubApp(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChampionsHubApp(viewModel: ChampionsViewModel) {
    var currentTab by remember { mutableStateOf(AppTab.CHALLENGES) }

    val challenges by viewModel.challenges.collectAsStateWithLifecycle()
    val filteredSubmissions by viewModel.filteredSubmissions.collectAsStateWithLifecycle()
    val allSubmissions by viewModel.allSubmissions.collectAsStateWithLifecycle()
    val milestones by viewModel.milestones.collectAsStateWithLifecycle()
    val userUpvotes by viewModel.userUpvotesSet.collectAsStateWithLifecycle()

    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val sortOption by viewModel.selectedSortOption.collectAsStateWithLifecycle()
    val selectedTournamentFilter by viewModel.selectedTournamentFilter.collectAsStateWithLifecycle()

    val selectedSubmission by viewModel.selectedSubmission.collectAsStateWithLifecycle()
    val showSubmitDialog by viewModel.showSubmitDialog.collectAsStateWithLifecycle()
    val showMilestoneDialog by viewModel.showMilestoneDialog.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()

    // Live Tournament Leaderboard States
    val filteredTournamentPlayers by viewModel.filteredTournamentPlayers.collectAsStateWithLifecycle()
    val selectedPlayerSortColumn by viewModel.selectedPlayerSortColumn.collectAsStateWithLifecycle()
    val playerSortOrder by viewModel.playerSortOrder.collectAsStateWithLifecycle()
    val selectedDivision by viewModel.selectedDivision.collectAsStateWithLifecycle()
    val playerSearchQuery by viewModel.playerSearchQuery.collectAsStateWithLifecycle()

    // If a project detail is selected, show full detail screen
    if (selectedSubmission != null) {
        val currentSub = selectedSubmission!!
        ProjectDetailScreen(
            submission = currentSub,
            isUpvoted = userUpvotes.contains(currentSub.id),
            onUpvoteClick = { viewModel.toggleUpvote(currentSub) },
            onBackClick = { viewModel.selectSubmission(null) }
        )
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "PRO LEAGUE",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldPrimary,
                            letterSpacing = androidx.compose.ui.unit.TextUnit(1.5f, androidx.compose.ui.unit.TextUnitType.Sp)
                        )
                        Text(
                            text = "Champions Hub",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                actions = {
                    Box(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(GoldPrimary, GoldSecondary)
                                )
                            )
                            .padding(2.dp)
                            .clip(CircleShape)
                            .background(DarkSurface)
                            .clickable { currentTab = AppTab.SETTINGS }
                            .testTag("top_bar_avatar_profile"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${userProfile.avatarEmblem} ${userProfile.avatarInitials}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            if (currentTab == AppTab.CHALLENGES || currentTab == AppTab.SHOWCASE) {
                FloatingActionButton(
                    onClick = { viewModel.openSubmitDialog() },
                    containerColor = GoldPrimary,
                    contentColor = Color(0xFF1D192B),
                    modifier = Modifier.testTag("fab_submit_project")
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Submit Build")
                }
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                modifier = Modifier.testTag("bottom_navigation_bar")
            ) {
                AppTab.values().forEach { tab ->
                    val isSelected = currentTab == tab
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { currentTab = tab },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.title
                            )
                        },
                        label = {
                            Text(
                                text = tab.title,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF1D192B),
                            selectedTextColor = MaterialTheme.colorScheme.onSurface,
                            indicatorColor = CyanAccent,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        ),
                        modifier = Modifier.testTag(tab.tag)
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Crossfade(targetState = currentTab, label = "TabSwitch") { tab ->
                when (tab) {
                    AppTab.CHALLENGES -> ChallengesScreen(
                        challenges = challenges,
                        onOpenSubmitDialog = { viewModel.openSubmitDialog() },
                        onChallengeClick = { challenge ->
                            // Filter leaderboard to this challenge or open showcase
                            viewModel.onCategorySelect(challenge.category)
                            currentTab = AppTab.LEADERBOARD
                        }
                    )

                    AppTab.LEADERBOARD -> LeaderboardScreen(
                        submissions = filteredSubmissions,
                        userUpvotes = userUpvotes,
                        searchQuery = searchQuery,
                        onSearchQueryChange = { viewModel.onSearchQueryChange(it) },
                        selectedCategory = selectedCategory,
                        onCategorySelect = { viewModel.onCategorySelect(it) },
                        sortOption = sortOption,
                        onSortOptionSelect = { viewModel.onSortOptionSelect(it) },
                        selectedTournamentFilter = selectedTournamentFilter,
                        onTournamentFilterSelect = { viewModel.onTournamentFilterSelect(it) },
                        onUpvoteClick = { viewModel.toggleUpvote(it) },
                        onSubmissionClick = { viewModel.selectSubmission(it) },
                        tournamentPlayers = filteredTournamentPlayers,
                        selectedPlayerSortColumn = selectedPlayerSortColumn,
                        playerSortOrder = playerSortOrder,
                        onSortColumnToggle = { viewModel.onTogglePlayerSort(it) },
                        selectedDivision = selectedDivision,
                        onDivisionSelect = { viewModel.onSelectDivision(it) },
                        playerSearchQuery = playerSearchQuery,
                        onPlayerSearchQueryChange = { viewModel.onPlayerSearchQueryChange(it) },
                        onBoostPlayerScore = { viewModel.boostPlayerScore(it) },
                        onSimulateRound = { viewModel.simulateLiveRound() }
                    )

                    AppTab.SHOWCASE -> ShowcaseScreen(
                        submissions = allSubmissions,
                        userUpvotes = userUpvotes,
                        onUpvoteClick = { viewModel.toggleUpvote(it) },
                        onSubmissionClick = { viewModel.selectSubmission(it) }
                    )

                    AppTab.ACTIVITY -> ActivityFeedScreen(
                        milestones = milestones,
                        onOpenMilestoneDialog = { viewModel.openMilestoneDialog() }
                    )

                    AppTab.ANALYTICS -> AnalyticsScreen(
                        submissions = allSubmissions
                    )

                    AppTab.SETTINGS -> AccountSettingsScreen(
                        profile = userProfile,
                        onSaveProfile = { viewModel.updateUserProfile(it) }
                    )
                }
            }
        }
    }

    // Modal Dialogs
    if (showSubmitDialog) {
        SubmitProjectDialog(
            onDismiss = { viewModel.closeSubmitDialog() },
            onSubmit = { challengeId, title, tagline, description, teamName, authorName, revenue, category, techStackTags, demoUrl ->
                viewModel.submitProject(
                    challengeId = challengeId,
                    title = title,
                    tagline = tagline,
                    description = description,
                    teamName = teamName,
                    authorName = authorName,
                    revenue = revenue,
                    category = category,
                    techStackTags = techStackTags,
                    demoUrl = demoUrl
                )
            }
        )
    }

    if (showMilestoneDialog) {
        LogMilestoneDialog(
            onDismiss = { viewModel.closeMilestoneDialog() },
            onSubmit = { teamName, title, description, mrr, category ->
                viewModel.postMilestone(teamName, title, description, mrr, category)
            }
        )
    }
}
