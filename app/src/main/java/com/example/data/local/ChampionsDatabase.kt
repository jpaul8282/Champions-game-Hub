package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.ChallengeEntity
import com.example.data.model.ChallengeTrackingEntity
import com.example.data.model.MilestoneEntity
import com.example.data.model.SubmissionEntity
import com.example.data.model.TeamMetricEntity
import com.example.data.model.TournamentPlayerEntity
import com.example.data.model.UserUpvoteEntity

@Database(
    entities = [
        ChallengeEntity::class,
        SubmissionEntity::class,
        MilestoneEntity::class,
        UserUpvoteEntity::class,
        TeamMetricEntity::class,
        ChallengeTrackingEntity::class,
        TournamentPlayerEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class ChampionsDatabase : RoomDatabase() {
    abstract fun dao(): ChampionsDao

    companion object {
        @Volatile
        private var INSTANCE: ChampionsDatabase? = null

        fun getDatabase(context: Context): ChampionsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ChampionsDatabase::class.java,
                    "champions_hub_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}

