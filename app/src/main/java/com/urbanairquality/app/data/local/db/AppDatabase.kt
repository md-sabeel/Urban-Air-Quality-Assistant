package com.urbanairquality.app.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.urbanairquality.app.data.local.db.dao.CommunityReportDao
import com.urbanairquality.app.data.local.db.dao.FamilyHealthProfileDao
import com.urbanairquality.app.data.local.db.dao.IndoorChecklistDao
import com.urbanairquality.app.data.local.db.entity.CommunityReportEntity
import com.urbanairquality.app.data.local.db.entity.FamilyHealthProfileEntity
import com.urbanairquality.app.data.local.db.entity.IndoorChecklistEntity

@Database(
    entities = [
        IndoorChecklistEntity::class,
        CommunityReportEntity::class,
        FamilyHealthProfileEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun indoorChecklistDao(): IndoorChecklistDao
    abstract fun communityReportDao(): CommunityReportDao
    abstract fun familyHealthProfileDao(): FamilyHealthProfileDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "urban_air_quality.db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
