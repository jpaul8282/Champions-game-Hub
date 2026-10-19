package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.SubmissionEntity
import com.example.data.model.TournamentPlayerEntity
import com.example.ui.theme.BlueAccent
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.GoldPrimary
import com.example.ui.viewmodel.PlayerSortColumn
import com.example.ui.viewmodel.SortOption
import com.example.ui.viewmodel.SortOrder
import com.example.ui.viewmodel.TournamentFilter

@Composable
fun LeaderboardScreen(
    submissions: List<SubmissionEntity>,
    userUpvotes: Set<String>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedCategory: String,
    onCategorySelect: (String) -> Unit,
    sortOption: SortOption,
    onSortOptionSelect: (SortOption) -> Unit,
    selectedTournamentFilter: TournamentFilter = TournamentFilter.OVERALL,
    onTournamentFilterSelect: (TournamentFilter) -> Unit = {},
    onUpvoteClick: (SubmissionEntity) -> Unit,
    onSubmissionClick: (SubmissionEntity) -> Unit,
    tournamentPlayers: List<TournamentPlayerEntity> = emptyList(),
    selectedPlayerSortColumn: PlayerSortColumn = PlayerSortColumn.RANK,
    playerSortOrder: SortOrder = SortOrder.ASCENDING,
    onSortColumnToggle: (PlayerSortColumn) -> Unit = {},
    selectedDivision: String = "All",
    onDivisionSelect: (String) -> Unit = {},
    playerSearchQuery: String = "",
    onPlayerSearchQueryChange: (String) -> Unit = {},
    onBoostPlayerScore: (String) -> Unit = {},
    onSimulateRound: () -> Unit = {}
) {
    var selectedLeaderboardMode by remember { mutableIntStateOf(0) } // 0: Live Tournament Standings, 1: Project Builds
    val categories = listOf("All", "SaaS / Fullstack", "Esports & Gaming", "Artificial Intelligence")
    var sortMenuExpanded by remember { mutableStateOf(false) }

    val top3 = submissions.take(3)
    val remainingSubmissions = submissions.drop(3)

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .testTag("leaderboard_screen_list"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- View Mode Selector Tab Bar: Live Players vs Project Builds ---
        item {
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("leaderboard_view_mode_toggle"),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Tab 0: Live Standings (Room table with sortable Rank, Name, Total Score)
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selectedLeaderboardMode = 0 }
                            .testTag("tab_live_standings"),
                        shape = RoundedCornerShape(12.dp),
                        color = if (selectedLeaderboardMode == 0) GoldPrimary else Color.Transparent
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.FlashOn,
                                contentDescription = null,
                                tint = if (selectedLeaderboardMode == 0) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Live Standings",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (selectedLeaderboardMode == 0) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedLeaderboardMode == 0) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Tab 1: Project Builds
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selectedLeaderboardMode = 1 }
                            .testTag("tab_project_builds"),
                        shape = RoundedCornerShape(12.dp),
                        color = if (selectedLeaderboardMode == 1) GoldPrimary else Color.Transparent
                    ) {
                        Row(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.WorkspacePremium,
                                contentDescription = null,
                                tint = if (selectedLeaderboardMode == 1) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Project Builds",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (selectedLeaderboardMode == 1) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedLeaderboardMode == 1) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        if (selectedLeaderboardMode == 0) {
            // =========================================================================
            // MODE 0: LIVE TOURNAMENT LEADERBOARD TABLE (Sortable Rank, Name, Total Score)
            // =========================================================================
            item {
                LiveTournamentLeaderboardTable(
                    players = tournamentPlayers,
                    selectedSortColumn = selectedPlayerSortColumn,
                    sortOrder = playerSortOrder,
                    onSortColumnToggle = onSortColumnToggle,
                    selectedDivision = selectedDivision,
                    onDivisionSelect = onDivisionSelect,
                    searchQuery = playerSearchQuery,
                    onSearchQueryChange = onPlayerSearchQueryChange,
                    onBoostScore = onBoostPlayerScore,
                    onSimulateRound = onSimulateRound
                )
            }
        } else {
            // =========================================================================
            // MODE 1: PROJECT SUBMISSIONS LEADERBOARD
            // =========================================================================

            // Tournament Rankings Filter Banner
            item {
                TournamentRankingFilterBar(
                    selectedFilter = selectedTournamentFilter,
                    onFilterSelect = onTournamentFilterSelect,
                    matchingCount = submissions.size
                )
            }

            // Search & Sort Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchQueryChange,
                        placeholder = { Text("Search apps, teams, creators...") },
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldPrimary
                        ),
                        modifier = Modifier
                        .weight(1f)
                        .testTag("leaderboard_search_input")
                )

                Box {
                    IconButton(
                        onClick = { sortMenuExpanded = true },
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
                            .testTag("leaderboard_sort_menu_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = "Sort",
                            tint = GoldPrimary
                        )
                    }

                    DropdownMenu(
                        expanded = sortMenuExpanded,
                        onDismissRequest = { sortMenuExpanded = false }
                    ) {
                        SortOption.values().forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option.label) },
                                onClick = {
                                    onSortOptionSelect(option)
                                    sortMenuExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        // Category / Division Chips
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(categories) { cat ->
                    val isSelected = cat == selectedCategory
                    FilterChip(
                        selected = isSelected,
                        onClick = { onCategorySelect(cat) },
                        label = { Text(cat, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GoldPrimary,
                            selectedLabelColor = Color.Black
                        ),
                        modifier = Modifier.testTag("category_chip_$cat")
                    )
                }
            }
        }

        // Champions Podium Top 3 Section
        if (top3.isNotEmpty() && searchQuery.isBlank() && selectedCategory == "All") {
            item {
                Text(
                    text = "🏆 Champions Podium • ${selectedTournamentFilter.title}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Rank 2 (Silver)
                    if (top3.size >= 2) {
                        PodiumCard(
                            submission = top3[1],
                            rank = 2,
                            badgeColor = Color(0xFFC0C0C0),
                            isUpvoted = userUpvotes.contains(top3[1].id),
                            onUpvote = { onUpvoteClick(top3[1]) },
                            onClick = { onSubmissionClick(top3[1]) },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    // Rank 1 (Gold) - Higher elevation
                    if (top3.isNotEmpty()) {
                        PodiumCard(
                            submission = top3[0],
                            rank = 1,
                            badgeColor = GoldPrimary,
                            isUpvoted = userUpvotes.contains(top3[0].id),
                            onUpvote = { onUpvoteClick(top3[0]) },
                            onClick = { onSubmissionClick(top3[0]) },
                            modifier = Modifier.weight(1.1f)
                        )
                    }

                    // Rank 3 (Bronze)
                    if (top3.size >= 3) {
                        PodiumCard(
                            submission = top3[2],
                            rank = 3,
                            badgeColor = Color(0xFFCD7F32),
                            isUpvoted = userUpvotes.contains(top3[2].id),
                            onUpvote = { onUpvoteClick(top3[2]) },
                            onClick = { onSubmissionClick(top3[2]) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Leaderboard Ranking List Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (top3.isNotEmpty() && searchQuery.isBlank() && selectedCategory == "All") "${selectedTournamentFilter.title} Standings" else "Leaderboard Results",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "Sorted by: ${sortOption.label}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Remaining Standings Items
        val displayList = if (searchQuery.isBlank() && selectedCategory == "All") remainingSubmissions else submissions

        if (displayList.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Leaderboard,
                            contentDescription = null,
                            tint = GoldPrimary,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No Submissions Found",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Try clearing your search query or choosing another category.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            itemsIndexed(displayList, key = { _, sub -> sub.id }) { index, submission ->
                val actualRank = if (searchQuery.isBlank() && selectedCategory == "All") index + 4 else index + 1
                LeaderboardRankRow(
                    submission = submission,
                    rank = actualRank,
                    isUpvoted = userUpvotes.contains(submission.id),
                    onUpvoteClick = { onUpvoteClick(submission) },
                    onRowClick = { onSubmissionClick(submission) }
                )
            }
        }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun PodiumCard(
    submission: SubmissionEntity,
    rank: Int,
    badgeColor: Color,
    isUpvoted: Boolean,
    onUpvote: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (rank == 1) 6.dp else 2.dp),
        modifier = modifier
            .clickable { onClick() }
            .testTag("podium_card_rank_$rank")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Rank Crown Badge
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(badgeColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "#$rank",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = submission.title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = submission.teamName,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Revenue Badge
            Surface(
                color = GoldPrimary.copy(alpha = 0.15f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "$${submission.revenue.toInt()}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = GoldPrimary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Upvote Button
            Surface(
                color = if (isUpvoted) GoldPrimary else MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.clickable { onUpvote() }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ThumbUp,
                        contentDescription = "Upvote",
                        tint = if (isUpvoted) Color.Black else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${submission.upvotes}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isUpvoted) Color.Black else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun LeaderboardRankRow(
    submission: SubmissionEntity,
    rank: Int,
    isUpvoted: Boolean,
    onUpvoteClick: () -> Unit,
    onRowClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onRowClick() }
            .testTag("leaderboard_row_$rank")
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rank Number
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "#$rank",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Title, Team, and Category
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = submission.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${submission.teamName} • ${submission.category}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Revenue MRR Metric
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "$${submission.revenue.toInt()}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = GoldPrimary
                )
                Text(
                    text = "MRR",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Upvote Button
            Surface(
                color = if (isUpvoted) GoldPrimary else MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.clickable { onUpvoteClick() }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ThumbUp,
                        contentDescription = "Upvote",
                        tint = if (isUpvoted) Color.Black else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${submission.upvotes}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isUpvoted) Color.Black else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun TournamentRankingFilterBar(
    selectedFilter: TournamentFilter,
    onFilterSelect: (TournamentFilter) -> Unit,
    matchingCount: Int,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = modifier
            .fillMaxWidth()
            .testTag("tournament_ranking_filter_bar")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "TOURNAMENT RANKINGS",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = GoldPrimary,
                        letterSpacing = androidx.compose.ui.unit.TextUnit(1.2f, androidx.compose.ui.unit.TextUnitType.Sp)
                    )
                    Text(
                        text = "Select Leaderboard View",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = "$matchingCount Builds",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Scrollable Segmented Filter Buttons
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(TournamentFilter.values()) { filter ->
                    val isSelected = filter == selectedFilter
                    val icon = when (filter) {
                        TournamentFilter.OVERALL -> Icons.Default.EmojiEvents
                        TournamentFilter.MRR -> Icons.Default.AttachMoney
                        TournamentFilter.UPVOTES -> Icons.Default.ThumbUp
                        TournamentFilter.RECENT -> Icons.Default.Leaderboard
                    }

                    Surface(
                        onClick = { onFilterSelect(filter) },
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) GoldPrimary else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.testTag("tournament_filter_${filter.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = filter.title,
                                tint = if (isSelected) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = filter.title,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                                color = if (isSelected) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = selectedFilter.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )
        }
    }
}
