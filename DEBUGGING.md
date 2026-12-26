# Debugging & Troubleshooting Guide — Champions Hub

This guide provides diagnostics, commands, and resolution workflows for debugging **Champions Hub** across compilation, runtime, Room database persistence, ProGuard de-obfuscation, and Jetpack Compose UI states.

---

## 1. Quick Diagnostic Checklist

| Check | Tool / Command | Expected Result |
|---|---|---|
| **Applet Build Verification** | `compile_applet` | `Build succeeded - the applet is compiled` |
| **Unit & Database Tests** | `gradle :app:testDebugUnitTest` | All unit tests & Robolectric passes |
| **Lint Syntax Verification** | `lint_applet` | No fatal syntax or unresolved reference errors |
| **Room Schema Integrity** | Inspect `ChampionsDatabase.kt` | Schema version matches entity definitions |

---

## 2. Room Database Debugging

### 2.1 Schema Version Mismatch (`IllegalStateException`)
- **Symptoms:** App crashes on startup with `Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number.`
- **Cause:** Changes were made to `TournamentPlayerEntity` or other entities without incrementing `version` in `@Database(version = X)`.
- **Fix:**
  1. Increment database version in `ChampionsDatabase.kt` (e.g. from version 2 to version 3).
  2. Implement corresponding `Migration` object (e.g., `MIGRATION_2_3`).
  3. Ensure `fallbackToDestructiveMigration()` is configured as a fallback during development:
     ```kotlin
     Room.databaseBuilder(context, ChampionsDatabase::class.java, "champions_database.db")
         .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
         .fallbackToDestructiveMigration()
         .build()
     ```

### 2.2 Inspecting Database SQLite Tables via Terminal / ADB
When debugging in standard Android environments with adb shell:
```bash
# Query active tournament players
sqlite3 /data/data/com.example/databases/champions_database.db \
  "SELECT rank, name, teamName, totalScore, tier, division FROM tournament_players ORDER BY rank ASC LIMIT 10;"

# Verify table schema definition
sqlite3 /data/data/com.example/databases/champions_database.db ".schema tournament_players"
```

---

## 3. ProGuard & R8 Obfuscation Debugging

### 3.1 De-obfuscating Release Crash Stack Traces (`retrace`)
When release builds produce obfuscated stack traces (e.g., `at com.a.b.c.d(Unknown Source:1)`):
```bash
# Using Android SDK command-line retrace utility with mapping.txt
$ANDROID_HOME/cmdline-tools/latest/bin/retrace \
    app/build/outputs/mapping/release/mapping.txt \
    obfuscated_stacktrace.txt
```

### 3.2 Missing Class / Method in Release Build
- If an entity or DAO fails at runtime only in release/minified builds, verify that `app/proguard-rules.pro` includes:
  ```proguard
  -keep @androidx.room.Entity class * { *; }
  -keep @androidx.room.Dao interface * { *; }
  -keep class com.example.data.model.** { *; }
  ```

---

## 4. Jetpack Compose UI & State Debugging

### 4.1 UI Component TestTags
All key interactive and testable elements include standardized Compose test tags for test automation and UI identification:
- `live_tournament_leaderboard_component`: Root container for the live tournament table
- `column_header_rank`: Interactive sort toggle for player rank
- `column_header_name`: Interactive sort toggle for player name
- `column_header_score`: Interactive sort toggle for total score
- `live_simulate_round_button`: Simulator button triggering Room updates
- `boost_player_button_<id>`: Quick cheer point booster button
- `tab_live_standings` / `tab_project_builds`: Leaderboard view mode selector
- `tab_ssf_badges`: SSF Badges & Trophy Vault tab
- `ssf_badge_card_<id>`: Individual SSF badge cards
- `dialog_equip_badge_button`: Equip SSF badge to user profile

### 4.2 Recomposition Optimization
- Ensure collections passed into LazyColumn items use stable keys:
  ```kotlin
  items(players, key = { it.id }) { player ->
      PlayerTableRowItem(...)
  }
  ```
- Use `remember` and `derivedStateOf` when filtering or sorting large lists in UI components.

---

## 5. Logcat Filtering Patterns

To monitor live tournament events, Room queries, and simulation deltas:
```bash
# Filter by Champions Hub application logs
logcat -s "ChampionsHub" "ChampionsViewModel" "Room"

# Filter only crash exceptions
logcat *:E | grep -iE "AndroidRuntime|FATAL"
```
