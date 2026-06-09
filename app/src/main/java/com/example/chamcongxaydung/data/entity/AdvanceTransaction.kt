package com.example.chamcongxaydung.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "advance_transactions")
data class AdvanceTransaction(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val workerId: Int,
    val amount: Double,
    val date: String,
    val type: String,
    val note: String = ""
)