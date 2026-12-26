package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.GoldSecondary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class UserProfileState(
    val name: String = "John Doe",
    val handle: String = "@johndoe_apex",
    val teamName: String = "Team Apex",
    val bio: String = "Building high-performance SaaS tools & competing in Champions League 2026.",
    val avatarInitials: String = "JD",
    val avatarEmblem: String = "👑",
    val avatarColorHex: String = "#FFD700",
    val enableMilestoneAlerts: Boolean = true,
    val enableLeaderboardAlerts: Boolean = true,
    val equippedSsfBadgeId: String = "ssf_iron_will",
    val equippedSsfBadgeTitle: String = "SSF Iron Will",
    val equippedSsfBadgeEmblem: String = "🛡️"
)

data class ChatMessage(
    val id: String = java.util.UUID.randomUUID().toString(),
    val isBot: Boolean,
    val text: String,
    val timestamp: String = "Just now"
)

val AVATAR_EMBLEMS = listOf(
    "👑" to "Crown Champion",
    "⚡" to "Cyber Spark",
    "🛡️" to "Neon Knight",
    "🏆" to "Gold Trophy",
    "🤖" to "Quantum AI",
    "🎮" to "Pixel Hero",
    "🔥" to "Streak Flame",
    "🚀" to "Launch Rocket"
)

val AVATAR_COLORS = listOf(
    "#FFD700" to Color(0xFFFFD700), // Gold
    "#00E5FF" to Color(0xFF00E5FF), // Cyan Accent
    "#AB47BC" to Color(0xFFAB47BC), // Purple Cyber
    "#FF5252" to Color(0xFFFF5252), // Flame Red
    "#69F0AE" to Color(0xFF69F0AE), // Emerald Green
    "#FFAB40" to Color(0xFFFFAB40)  // Deep Amber
)

@Composable
fun AccountSettingsScreen(
    profile: UserProfileState,
    onSaveProfile: (UserProfileState) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .testTag("account_settings_screen")
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Title Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Account Settings",
                tint = GoldPrimary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "ACCOUNT & ASSISTANT",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = GoldPrimary,
                    letterSpacing = 1.2.sp
                )
                Text(
                    text = "Settings & AI Chatbot",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tab Selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(4.dp)
        ) {
            Surface(
                onClick = { selectedTab = 0 },
                shape = RoundedCornerShape(12.dp),
                color = if (selectedTab == 0) GoldPrimary else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .testTag("tab_profile_avatar")
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 10.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = if (selectedTab == 0) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Profile",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (selectedTab == 0) FontWeight.Bold else FontWeight.Medium,
                        color = if (selectedTab == 0) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                onClick = { selectedTab = 1 },
                shape = RoundedCornerShape(12.dp),
                color = if (selectedTab == 1) GoldPrimary else Color.Transparent,
                modifier = Modifier
                    .weight(1.2f)
                    .testTag("tab_ssf_badges")
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 10.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = null,
                        tint = if (selectedTab == 1) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "SSF Badges",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (selectedTab == 1) FontWeight.Bold else FontWeight.Medium,
                        color = if (selectedTab == 1) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                onClick = { selectedTab = 2 },
                shape = RoundedCornerShape(12.dp),
                color = if (selectedTab == 2) GoldPrimary else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .testTag("tab_ai_chatbot")
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 10.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.SmartToy,
                        contentDescription = null,
                        tint = if (selectedTab == 2) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "AI Chat",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (selectedTab == 2) FontWeight.Bold else FontWeight.Medium,
                        color = if (selectedTab == 2) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (selectedTab) {
            0 -> ProfileAndAvatarSection(
                initialProfile = profile,
                onSave = onSaveProfile
            )
            1 -> SsfBadgesVaultScreen(
                equippedBadgeId = profile.equippedSsfBadgeId,
                onEquipBadge = { badge ->
                    onSaveProfile(
                        profile.copy(
                            equippedSsfBadgeId = badge.id,
                            equippedSsfBadgeTitle = badge.title,
                            equippedSsfBadgeEmblem = badge.iconEmblem
                        )
                    )
                }
            )
            else -> AIChatbotSection()
        }
    }
}

@Composable
fun ProfileAndAvatarSection(
    initialProfile: UserProfileState,
    onSave: (UserProfileState) -> Unit
) {
    var name by remember { mutableStateOf(initialProfile.name) }
    var handle by remember { mutableStateOf(initialProfile.handle) }
    var teamName by remember { mutableStateOf(initialProfile.teamName) }
    var bio by remember { mutableStateOf(initialProfile.bio) }
    var initials by remember { mutableStateOf(initialProfile.avatarInitials) }
    var emblem by remember { mutableStateOf(initialProfile.avatarEmblem) }
    var colorHex by remember { mutableStateOf(initialProfile.avatarColorHex) }
    var enableMilestones by remember { mutableStateOf(initialProfile.enableMilestoneAlerts) }
    var enableLeaderboard by remember { mutableStateOf(initialProfile.enableLeaderboardAlerts) }

    var isSavedNoticeVisible by remember { mutableStateOf(false) }

    val activeColor = remember(colorHex) {
        AVATAR_COLORS.find { it.first == colorHex }?.second ?: GoldPrimary
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Avatar Preview Card
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "AVATAR LIVE PREVIEW",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = GoldPrimary,
                        letterSpacing = 1.2.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Main Avatar Badge
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        activeColor.copy(alpha = 0.8f),
                                        activeColor.copy(alpha = 0.2f)
                                    )
                                )
                            )
                            .border(3.dp, activeColor, CircleShape)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = emblem,
                                fontSize = 32.sp
                            )
                            Text(
                                text = initials.ifBlank { "JD" },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = name.ifBlank { "John Doe" },
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${handle.ifBlank { "@johndoe" }} • ${teamName.ifBlank { "Team Apex" }}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = GoldPrimary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Equipped SSF Badge Pill
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = GoldPrimary.copy(alpha = 0.15f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(text = initialProfile.equippedSsfBadgeEmblem, fontSize = 14.sp)
                            Text(
                                text = initialProfile.equippedSsfBadgeTitle,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = GoldPrimary
                            )
                        }
                    }
                }
            }
        }

        // Emblem Customizer
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Choose Emblem Icon",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(AVATAR_EMBLEMS) { (icon, label) ->
                            val isSelected = emblem == icon
                            Surface(
                                onClick = { emblem = icon },
                                shape = RoundedCornerShape(16.dp),
                                color = if (isSelected) GoldPrimary else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.testTag("emblem_chip_$icon")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = icon, fontSize = 20.sp)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) Color(0xFF1D192B) else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Choose Theme Color",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AVATAR_COLORS.forEach { (hex, color) ->
                            val isSelected = colorHex == hex
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(color)
                                    .border(
                                        width = if (isSelected) 3.dp else 0.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.onBackground else Color.Transparent,
                                        shape = CircleShape
                                    )
                                    .clickable { colorHex = hex }
                                    .testTag("avatar_color_$hex")
                            ) {
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Selected Color",
                                        tint = Color(0xFF1D192B),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Profile Details Form
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Profile Information",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                            if (it.isNotBlank()) {
                                initials = it.split(" ").mapNotNull { word -> word.firstOrNull()?.toString() }.take(2).joinToString("").uppercase()
                            }
                        },
                        label = { Text("Display Name") },
                        modifier = Modifier.fillMaxWidth().testTag("input_profile_name"),
                        singleLine = true
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = handle,
                            onValueChange = { handle = it },
                            label = { Text("Handle") },
                            modifier = Modifier.weight(1f).testTag("input_profile_handle"),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = teamName,
                            onValueChange = { teamName = it },
                            label = { Text("Team / Guild") },
                            modifier = Modifier.weight(1f).testTag("input_profile_team"),
                            singleLine = true
                        )
                    }

                    OutlinedTextField(
                        value = bio,
                        onValueChange = { bio = it },
                        label = { Text("Bio / Tagline") },
                        modifier = Modifier.fillMaxWidth().testTag("input_profile_bio"),
                        maxLines = 3
                    )
                }
            }
        }

        // Notification Preferences
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Tournament Preferences",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Milestone & Activity Alerts",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Receive updates when rival teams post MRR milestones",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = enableMilestones,
                            onCheckedChange = { enableMilestones = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = GoldPrimary)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Leaderboard Rank Notifications",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Get notified when your rank changes on Grand Finals standings",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = enableLeaderboard,
                            onCheckedChange = { enableLeaderboard = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = GoldPrimary)
                        )
                    }
                }
            }
        }

        // Save Button & Confirmation Notice
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Button(
                    onClick = {
                        val updated = UserProfileState(
                            name = name,
                            handle = handle,
                            teamName = teamName,
                            bio = bio,
                            avatarInitials = initials,
                            avatarEmblem = emblem,
                            avatarColorHex = colorHex,
                            enableMilestoneAlerts = enableMilestones,
                            enableLeaderboardAlerts = enableLeaderboard
                        )
                        onSave(updated)
                        isSavedNoticeVisible = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary, contentColor = Color(0xFF1D192B)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("btn_save_profile")
                ) {
                    Icon(imageVector = Icons.Default.Check, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save Profile Changes", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }

                if (isSavedNoticeVisible) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "✓ Profile & Avatar updated successfully!",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = CyanAccent
                    )
                }
            }
        }
    }
}

@Composable
fun AIChatbotSection() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                isBot = true,
                text = "👋 Welcome Champion! I'm your official **Champions League AI Assistant**. Ask me anything about Grand Finals 2026, MRR verification, rules, or tips to boost your ranking!"
            )
        )
    }

    var inputText by remember { mutableStateOf("") }
    var isThinking by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    val promptChips = listOf(
        "🏆 When are Grand Finals?",
        "💰 How is MRR calculated?",
        "🚀 How to submit a project?",
        "🔥 Tips to boost ranking"
    )

    fun handleSend(textToSend: String) {
        if (textToSend.isBlank()) return
        val userQuery = textToSend.trim()
        messages.add(ChatMessage(isBot = false, text = userQuery))
        inputText = ""
        isThinking = true

        coroutineScope.launch {
            listState.animateScrollToItem(messages.size - 1)
            delay(1200)

            val reply = generateBotResponse(userQuery)
            messages.add(ChatMessage(isBot = true, text = reply))
            isThinking = false
            delay(100)
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .testTag("ai_chatbot_section")
    ) {
        // Quick Prompt Chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            items(promptChips) { chipText ->
                Surface(
                    onClick = { handleSend(chipText) },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.testTag("prompt_chip_${chipText.take(10)}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = GoldPrimary,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = chipText,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Messages List
        LazyColumn(
            state = listState,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(messages, key = { it.id }) { msg ->
                ChatMessageItem(message = msg)
            }

            if (isThinking) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(8.dp)
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            color = GoldPrimary,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Champion AI is typing...",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Chat Input Box
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = { Text("Ask about Grand Finals, rules, MRR...") },
                modifier = Modifier
                    .weight(1f)
                    .testTag("input_chat_message"),
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GoldPrimary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                ),
                maxLines = 3
            )

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = { handleSend(inputText) },
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(GoldPrimary)
                    .testTag("btn_send_chat_message")
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Send",
                    tint = Color(0xFF1D192B)
                )
            }
        }
    }
}

@Composable
fun ChatMessageItem(message: ChatMessage) {
    val isBot = message.isBot
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isBot) Arrangement.Start else Arrangement.End
    ) {
        if (isBot) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(GoldPrimary)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.SmartToy,
                    contentDescription = "Bot",
                    tint = Color(0xFF1D192B),
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Surface(
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (isBot) 4.dp else 18.dp,
                bottomEnd = if (isBot) 18.dp else 4.dp
            ),
            color = if (isBot) MaterialTheme.colorScheme.surfaceVariant else GoldPrimary,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isBot) MaterialTheme.colorScheme.onSurfaceVariant else Color(0xFF1D192B),
                modifier = Modifier.padding(14.dp)
            )
        }
    }
}

private fun generateBotResponse(query: String): String {
    val q = query.lowercase()
    return when {
        q.contains("grand finals") || q.contains("schedule") || q.contains("when") -> {
            "📅 **Grand Finals 2026 Schedule**:\n" +
                    "• Aug 15: SaaS Speedrun 24-hr MRR Race\n" +
                    "• Aug 16: Mobile App Sprint & AI Model Challenge\n" +
                    "• Aug 17: Esports & Gaming 5v5 Championship\n" +
                    "• Aug 18: VC Pitch Final & $125,000 Award Ceremony!"
        }
        q.contains("mrr") || q.contains("revenue") || q.contains("calculate") -> {
            "💰 **MRR Verification Rules**:\n" +
                    "Monthly Recurring Revenue (MRR) is verified via Stripe or active subscriber metrics. Log milestones on the Activity tab to update your team's score!"
        }
        q.contains("submit") || q.contains("project") || q.contains("build") -> {
            "🚀 **Submitting Your Build**:\n" +
                    "Tap the '+' FAB on the Challenges or Showcase tab. Fill in your project name, live demo URL, category, and verified revenue or user traction."
        }
        q.contains("rank") || q.contains("tip") || q.contains("score") -> {
            "🔥 **Ranking Tips**:\n" +
                    "1. Update your MRR regularly with milestone posts.\n" +
                    "2. Collect community upvotes on the Leaderboard.\n" +
                    "3. Complete targeted Challenge bounties for bonus multiplier points!"
        }
        q.contains("game") || q.contains("esports") || q.contains("gaming") -> {
            "🎮 **Esports & Gaming League**:\n" +
                    "Top gaming guilds compete based on Peak Concurrent Users (CCU), match telemetry, and player engagement."
        }
        else -> {
            "⚡ Great query! The Champions League is in full swing. Make sure to check the Leaderboard filters for 'MRR Champions' or 'Fan Favorites', and submit your latest build updates via the '+' button!"
        }
    }
}
