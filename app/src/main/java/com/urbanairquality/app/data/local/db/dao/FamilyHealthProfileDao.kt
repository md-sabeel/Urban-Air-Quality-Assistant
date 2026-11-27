package com.urbanairquality.app.data.local.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.urbanairquality.app.data.local.db.entity.FamilyHealthProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FamilyHealthProfileDao {
    @Query("SELECT * FROM family_health_profiles ORDER BY id ASC")
    fun getAllProfiles(): Flow<List<FamilyHealthProfileEntity>>

    @Query("SELECT COUNT(*) FROM family_health_profiles")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: FamilyHealthProfileEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(profiles: List<FamilyHealthProfileEntity>)

    @Update
    suspend fun updateProfile(profile: FamilyHealthProfileEntity)

    @Delete
    suspend fun deleteProfile(profile: FamilyHealthProfileEntity)
}
