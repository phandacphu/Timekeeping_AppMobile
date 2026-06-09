package com.example.chamcongxaydung.data.dao

import androidx.room.*
import com.example.chamcongxaydung.data.entity.AdvanceTransaction

@Dao
interface AdvanceTransactionDao {

    @Insert
    suspend fun insertTransaction(
        transaction: AdvanceTransaction
    )

    @Query("""
        SELECT *
        FROM advance_transactions
        WHERE workerId = :workerId
        ORDER BY id DESC
    """)
    suspend fun getTransactionsByWorker(
        workerId: Int
    ): List<AdvanceTransaction>

    @Query("""
        SELECT *
        FROM advance_transactions
    """)
    suspend fun getAllTransactions(): List<AdvanceTransaction>

    @Query("""
    SELECT SUM(amount)
    FROM advance_transactions
    WHERE workerId = :workerId
    """)
    suspend fun getTotalAdvance(
        workerId: Int
    ): Double?

    @Query("""
    SELECT date
    FROM advance_transactions
    WHERE workerId = :workerId
    ORDER BY id DESC
    LIMIT 1
    """)
    suspend fun getLastAdvanceDate(
        workerId: Int
    ): String?



}