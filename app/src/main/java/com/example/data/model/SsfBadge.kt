package com.example.data.model

import androidx.compose.ui.graphics.Color

enum class SsfBadgeTier(
    val displayName: String,
    val primaryColor: Color,
    val glowColor: Color,
    val borderColor: Color,
    val tagColor: Color
) {
    BRONZE(
        displayName = "Bronze SSF",
        primaryColor = Color(0xFFCD7F32),
        glowColor = Color(0x33CD7F32),
        borderColor = Color(0xFFCD7F32),
        tagColor = Color(0xFFCD7F32)
    ),
    SILVER(
        displayName = "Silver SSF",
        primaryColor = Color(0xFFC0C0C0),
        glowColor = Color(0x33C0C0C0),
        borderColor = Color(0xFFE0E0E0),
        tagColor = Color(0xFFC0C0C0)
    ),
    GOLD(
        displayName = "Gold SSF",
        primaryColor = Color(0xFFFFD700),
        glowColor = Color(0x44FFD700),
        borderColor = Color(0xFFFFD700),
        tagColor = Color(0xFFFFD700)
    ),
    DIAMOND(
        displayName = "Diamond SSF",
        primaryColor = Color(0xFF00E5FF),
        glowColor = Color(0x4400E5FF),
        borderColor = Color(0xFF00E5FF),
        tagColor = Color(0xFF00E5FF)
    ),
    OBSIDIAN(
        displayName = "Obsidian SSF",
        primaryColor = Color(0xFFE040FB),
        glowColor = Color(0x44E040FB),
        borderColor = Color(0xFFEA80FC),
        tagColor = Color(0xFFE040FB)
    )
}

data class SsfBadge(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val tier: SsfBadgeTier,
    val iconEmblem: String,
    val rarityPercent: Double,
    val category: String,
    val points: Int,
    val isUnlocked: Boolean,
    val progress: Float,
    val criteria: String,
    val unlockedDate: String? = null,
    val isEquipped: Boolean = false
)

object SsfBadgeCatalog {
    val DEFAULT_BADGES = listOf(
        SsfBadge(
            id = "ssf_iron_will",
            title = "SSF Iron Will",
            subtitle = "Hardcore Mode • Level 100",
            description = "Completed an entire competitive tournament cycle 100% Solo Self-Found without utilizing team trades, external starter packs, or shared codebases.",
            tier = SsfBadgeTier.GOLD,
            iconEmblem = "🛡️",
            rarityPercent = 0.15,
            category = "Hardcore",
            points = 2500,
            isUnlocked = true,
            progress = 1.0f,
            criteria = "Maintain 0 external assets and complete 5 consecutive tournament milestones solo.",
            unlockedDate = "Oct 18, 2026",
            isEquipped = true
        ),
        SsfBadge(
            id = "ssf_grandmaster",
            title = "SSF Grandmaster",
            subtitle = "Endgame Conqueror • All Bosses",
            description = "Attained top 5 global leaderboard rank competing exclusively in Solo Self-Found league with custom-built architecture.",
            tier = SsfBadgeTier.DIAMOND,
            iconEmblem = "👑",
            rarityPercent = 0.08,
            category = "Endgame",
            points = 5000,
            isUnlocked = true,
            progress = 1.0f,
            criteria = "Achieve rank #5 or better in any official championship division while in SSF mode.",
            unlockedDate = "Oct 19, 2026",
            isEquipped = false
        ),
        SsfBadge(
            id = "ssf_speedrunner",
            title = "SSF Speedrunner",
            subtitle = "Fast Track • Sub-10h Build",
            description = "Delivered a fully verified, production-grade tournament submission from scratch in under 10 hours with zero dependencies.",
            tier = SsfBadgeTier.DIAMOND,
            iconEmblem = "⚡",
            rarityPercent = 1.10,
            category = "Speedrun",
            points = 3200,
            isUnlocked = true,
            progress = 1.0f,
            criteria = "Submit complete application within 10 hours of hackathon kickoff.",
            unlockedDate = "Oct 12, 2026",
            isEquipped = false
        ),
        SsfBadge(
            id = "ssf_untouchable",
            title = "SSF Untouchable",
            subtitle = "Zero Regression • Flawless Run",
            description = "Survives all automated test suites, QA stress testing, and real-time live rounds without a single fatal regression.",
            tier = SsfBadgeTier.OBSIDIAN,
            iconEmblem = "💎",
            rarityPercent = 0.02,
            category = "Hardcore",
            points = 7500,
            isUnlocked = false,
            progress = 0.85f,
            criteria = "Pass 50 live tournament stress simulations with 100% test pass rate.",
            unlockedDate = null,
            isEquipped = false
        ),
        SsfBadge(
            id = "ssf_zero_dependency",
            title = "SSF Zero Dependency",
            subtitle = "Vanilla Craft • Pure Kotlin",
            description = "Constructed full stack user experience using foundational native APIs and custom lightweight algorithms.",
            tier = SsfBadgeTier.SILVER,
            iconEmblem = "⚙️",
            rarityPercent = 4.20,
            category = "Architecture",
            points = 1500,
            isUnlocked = true,
            progress = 1.0f,
            criteria = "Keep third-party dependencies under 5 libraries in release build.",
            unlockedDate = "Oct 05, 2026",
            isEquipped = false
        ),
        SsfBadge(
            id = "ssf_solo_architect",
            title = "SSF Solo Architect",
            subtitle = "End-to-End • UI, DB & Logic",
            description = "Engineered responsive Jetpack Compose UI, Room local offline caching, and clean MVVM business logic as a single-person squad.",
            tier = SsfBadgeTier.GOLD,
            iconEmblem = "🏛️",
            rarityPercent = 2.40,
            category = "Architecture",
            points = 2800,
            isUnlocked = true,
            progress = 1.0f,
            criteria = "Deploy multi-screen architecture containing local persistence and reactive state.",
            unlockedDate = "Oct 14, 2026",
            isEquipped = false
        ),
        SsfBadge(
            id = "ssf_marathoner",
            title = "SSF 24h Marathoner",
            subtitle = "Continuous Sprint • Non-Stop",
            description = "Logged continuous milestone commits and active speedrun sessions during a 24-hour sprint window.",
            tier = SsfBadgeTier.BRONZE,
            iconEmblem = "🔥",
            rarityPercent = 8.50,
            category = "Speedrun",
            points = 1000,
            isUnlocked = true,
            progress = 1.0f,
            criteria = "Log at least 8 verified milestones within 24 hours.",
            unlockedDate = "Sep 28, 2026",
            isEquipped = false
        ),
        SsfBadge(
            id = "ssf_community_mentor",
            title = "SSF Open Grimoire",
            subtitle = "Knowledge Sharing • Pure Merit",
            description = "Published post-tournament architectural postmortem and guides helping junior competitors master Solo Self-Found tactics.",
            tier = SsfBadgeTier.SILVER,
            iconEmblem = "📜",
            rarityPercent = 3.80,
            category = "Community",
            points = 1800,
            isUnlocked = false,
            progress = 0.60f,
            criteria = "Publish project walkthrough and receive 50+ upvotes from community.",
            unlockedDate = null,
            isEquipped = false
        )
    )
}
