package com.example.chamcongxaydung.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class Project(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val projectName: String,
    val ownerName: String,
    val address: String,
    val imagePath: String = ""
)