package com.example.gardenreminder.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface GardenTaskDao {
    @Query("SELECT * FROM garden_tasks ORDER BY dueAtEpochMillis ASC")
    fun observeAll(): Flow<List<GardenTask>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: GardenTask): Long

    @Delete
    suspend fun delete(task: GardenTask)

    @Query("SELECT * FROM garden_tasks WHERE id = :id")
    suspend fun getById(id: Int): GardenTask?

    @Query("UPDATE garden_tasks SET isDone = 1 WHERE id = :id")
    suspend fun markDone(id: Int)

    @Query("UPDATE garden_tasks SET dueAtEpochMillis = :newDue WHERE id = :id")
    suspend fun updateDue(id: Int, newDue: Long)
}
