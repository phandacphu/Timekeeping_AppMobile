package com.example.chamcongxaydung.data.dao

import androidx.room.*
import com.example.chamcongxaydung.data.entity.Worker

@Dao
interface WorkerDao {

    @Insert
    suspend fun insert(worker: Worker)

    @Update
    suspend fun update(worker: Worker)

    @Delete
    suspend fun delete(worker: Worker)

    @Query("SELECT * FROM workers")
    suspend fun getAllWorkers(): List<Worker>

    @Query("SELECT * FROM workers WHERE id = :id")
    suspend fun getWorkerById(id: Int): Worker?
}