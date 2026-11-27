package com.urbanairquality.app.data.local.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.urbanairquality.app.data.local.db.entity.CommunityReportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CommunityReportDao {
    @Query("SELECT * FROM community_reports ORDER BY timestamp DESC")
    fun getAllReports(): Flow<List<CommunityReportEntity>>

    @Query("SELECT COUNT(*) FROM community_reports")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: CommunityReportEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(reports: List<CommunityReportEntity>)

    @Update
    suspend fun updateReport(report: CommunityReportEntity)

    @Delete
    suspend fun deleteReport(report: CommunityReportEntity)

    @Query("UPDATE community_reports SET upvotes = upvotes + 1 WHERE id = :id")
    suspend fun upvoteReport(id: Long)
}
