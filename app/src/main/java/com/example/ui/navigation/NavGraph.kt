package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppTab(val title: String, val icon: ImageVector, val tag: String) {
    CHALLENGES("Challenges", Icons.Default.EmojiEvents, "tab_challenges"),
    LEADERBOARD("Leaderboard", Icons.Default.Leaderboard, "tab_leaderboard"),
    SHOWCASE("Showcase", Icons.Default.RocketLaunch, "tab_showcase"),
    ACTIVITY("Activity", Icons.Default.Notifications, "tab_activity"),
    ANALYTICS("Analytics", Icons.Default.Analytics, "tab_analytics"),
    SETTINGS("Settings", Icons.Default.Person, "tab_settings")
}
