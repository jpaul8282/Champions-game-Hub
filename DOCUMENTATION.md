# Champions Hub — Architectural & Technical Documentation

Champions Hub is a native Android application built with **Jetpack Compose**, **Kotlin Coroutines & Flow**, **Room Persistence Library (v3)**, and **Material Design 3 (M3)**. It is designed for developers, competitors, and hackathon organizers to track real-time hackathon challenges, live multi-division tournament leaderboards, community app submissions, and Solo Self-Found (SSF) achievement badges.

---

## 1. System Architecture

The application adopts the **Clean Architecture & MVVM (Model-View-ViewModel)** pattern:

```
┌─────────────────────────────────────────────────────────────┐
│                 Jetpack Compose UI Layer                    │
│  MainActivity • LeaderboardScreen • SsfBadgesVaultScreen   │
│  LiveTournamentLeaderboardComponent • AccountSettingsScreen │
└──────────────────────────────▲──────────────────────────────┘
                               │ StateFlow & UI Events
┌──────────────────────────────┴──────────────────────────────┐
│                    ViewModel Layer                          │
│                  ChampionsViewModel                         │
│  Reactive StateFlows • Live Sorting • Search Filters        │
└──────────────────────────────▲──────────────────────────────┘
                               │ Flow Streams & Suspend Calls
┌──────────────────────────────┴──────────────────────────────┐
│                   Repository Layer                          │
│                 ChampionsRepository                         │
│  Single source of truth • Seeding • Simulation Mutators     │
└──────────────────────────────▲──────────────────────────────┘
                               │ DAO Queries
┌──────────────────────────────┴──────────────────────────────┐
│                 Room Database Engine (v3)                   │
│   TournamentPlayerEntity • SubmissionEntity • Challenge     │
│   MilestoneEntity • ChampionsDao • SQLite Storage           │
└─────────────────────────────────────────────────────────────┘
```

---

## 2. Core Modules & Features

### 2.1 Live Tournament Standings Table
- **Sortable Interactive Headers:** 3 primary interactive columns:
  - **Rank** (Ascending / Descending with Podium medal indicators 🥇, 🥈, 🥉)
  - **Player & Team Name** (Alphabetical A-Z / Z-A)
  - **Total Score** (Points descending/ascending with real-time score delta pill)
- **Division Filtering:** Filter dynamically by *All*, *SaaS Speedrun*, *Esports Gaming*, *AI Multimodal*, and *Mobile Sprint*.
- **Live Match Pulse & Simulator:** Reactive `simulateLiveTournamentRounds()` triggering Room score mutations and updating the leaderboard instantly via reactive Kotlin Flows.
- **Cheer / Boost (+150 pts):** Instant reactive point boosting with interactive modal inspection dialog.

---

### 2.2 Solo Self-Found (SSF) Badges & Trophy Vault
The **Solo Self-Found (SSF)** system celebrates pure individual developer merit—builders who compete 100% solo without external starter templates, team code sharing, or paid assets.

#### Badge Tiers:
- **Bronze SSF:** Entry-level milestones (`SSF 24h Marathoner`)
- **Silver SSF:** Architectural discipline (`SSF Zero Dependency`, `SSF Open Grimoire`)
- **Gold SSF:** High-tier competitive feats (`SSF Iron Will`, `SSF Solo Architect`)
- **Diamond SSF:** Grandmaster feats (`SSF Grandmaster`, `SSF Speedrunner`)
- **Obsidian SSF:** Legendary flawless executions (`SSF Untouchable`)

#### Features:
- **Trophy Vault Dashboard:** Displays total earned SSF Glory Points, unlocked count, and equipped badge with glowing tier border.
- **Badge Equip System:** Users can equip any unlocked SSF Badge to display on their global avatar preview, profile banner, and leaderboard card.
- **Badge Inspector Dialog:** Complete lore, rarity percentage (e.g. 0.08%), glory points, and unlock criteria checklist.

---

### 2.3 Room Database Entities (v3)

| Entity | Primary Key | Description |
|---|---|---|
| `TournamentPlayerEntity` | `id` (String) | Stores competitor rank, score, win rate, tier, division, emblem, and score delta |
| `SubmissionEntity` | `id` (String) | Hackathon project submissions, metrics, tags, demo URLs, and upvote counters |
| `ChallengeEntity` | `id` (String) | Active hackathon hack tracks, prize pools, deadlines, and requirements |
| `MilestoneEntity` | `id` (String) | Commit logs, sprint milestones, and progress verification checklist |

---

## 3. Google Play Store Content & Visual Marketing Assets

High-resolution promotional graphics generated for the Google Play Store listing:

1. **Feature Graphic Banner (1024x500 / 16:9)**:
   - `res/drawable/playstore_feature_banner_*.jpg`: Cyberpunk esports championship theme with 3D gold championship trophy, floating holographic tournament badges, and leaderboard telemetry.
2. **Screenshot 1 — Live Tournament Standings (9:16)**:
   - `res/drawable/playstore_shot_leaderboard_*.jpg`: Modern dark smartphone mockup showcasing live rankings, podium badges, and real-time score counters.
3. **Screenshot 2 — SSF Badges & Trophy Vault (9:16)**:
   - `res/drawable/playstore_shot_ssf_badges_*.jpg`: Metallic tier badges (Iron Will, Grandmaster, Speedrunner, Untouchable) and achievement progress vault.
4. **Screenshot 3 — Active Hackathons & Milestones (9:16)**:
   - `res/drawable/playstore_shot_challenges_*.jpg`: Live hackathon challenge cards, prize pools ($25,000), countdown timers, and milestone rings.
5. **Screenshot 4 — Community Showcase & AI Assistant (9:16)**:
   - `res/drawable/playstore_shot_showcase_*.jpg`: Community project cards with live upvotes, demo tags, and interactive AI mentor assistant.

---

## 4. Build & Production Optimization

- **ProGuard / R8 Rules (`app/proguard-rules.pro`):**
  - Keeps Room entities, DAOs, and TypeConverters from being obfuscated or stripped.
  - Preserves Jetpack Compose `@Composable` synthetic classes and lambda state holders.
  - Retains Kotlin Coroutine continuation frames for stack trace retrace debugging.
  - Removes production debug logs (`Log.d`, `Log.v`) to minimize binary footprint and avoid data leakage.
