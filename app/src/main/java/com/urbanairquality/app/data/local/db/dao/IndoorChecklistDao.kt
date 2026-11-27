package com.urbanairquality.app.data.local.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.urbanairquality.app.data.local.db.entity.IndoorChecklistEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface IndoorChecklistDao {
    @Query("SELECT * FROM indoor_checklist ORDER BY priority DESC, id ASC")
    fun getAllChecklistItems(): Flow<List<IndoorChecklistEntity>>

    @Query("SELECT COUNT(*) FROM indoor_checklist")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: IndoorChecklistEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<IndoorChecklistEntity>)

    @Update
    suspend fun updateItem(item: IndoorChecklistEntity)

    @Delete
    suspend fun deleteItem(item: IndoorChecklistEntity)

    @Query("UPDATE indoor_checklist SET isCompleted = :completed WHERE id = :id")
    suspend fun setCompleted(id: Long, completed: Boolean)
}
