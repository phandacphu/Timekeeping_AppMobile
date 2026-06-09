package com.example.chamcongxaydung.ui.advance

import com.example.chamcongxaydung.data.entity.Worker

data class AdvanceDisplay(
    val worker: Worker,
    val totalAdvance: Double,
    val lastDate: String?
)