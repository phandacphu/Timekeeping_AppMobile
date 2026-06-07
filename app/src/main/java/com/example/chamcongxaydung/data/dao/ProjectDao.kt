package com.example.chamcongxaydung.data.dao

import androidx.room.*
import com.example.chamcongxaydung.data.entity.Project

@Dao
interface ProjectDao {

    @Insert
    suspend fun insert(project: Project)

    @Update
    suspend fun update(project: Project)

    @Delete
    suspend fun delete(project: Project)

    @Query("SELECT * FROM projects")
    suspend fun getAllProjects(): List<Project>

    @Query("SELECT * FROM projects WHERE id = :id")
    suspend fun getProjectById(id: Int): Project?
}