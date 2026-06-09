package com.example.chamcongxaydung.ui.advance

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.databinding.ActivityDetailAdvanceBinding
import kotlinx.coroutines.launch
import java.text.DecimalFormat

class DetailAdvanceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailAdvanceBinding

    private var workerId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailAdvanceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        workerId = intent.getIntExtra("workerId", -1)

        if (workerId == -1) {
            finish()
            return
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.fabAddTransaction.setOnClickListener {

            val intent = Intent(
                this,
                AddAdvanceActivity::class.java
            )

            intent.putExtra(
                "workerId",
                workerId
            )

            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()

        loadData()
    }

    private fun loadData() {

        lifecycleScope.launch {

            val db =
                AppDatabaseProvider.getDatabase(this@DetailAdvanceActivity)

            val worker =
                db.workerDao().getWorkerById(workerId)

            worker?.let {

                binding.tvHeaderTitle.text =
                    it.fullName

                binding.tvWorkerName.text =
                    it.fullName

                binding.tvWorkerRole.text =
                    it.workerType
            }

            val transactions =
                db.advanceTransactionDao()
                    .getTransactionsByWorker(workerId)

            val total =
                transactions.sumOf {
                    it.amount
                }

            binding.tvTotalAdvanceAmount.text =
                DecimalFormat("#,###")
                    .format(total)

            binding.rvTransactionHistory.layoutManager =
                LinearLayoutManager(this@DetailAdvanceActivity)

            binding.rvTransactionHistory.adapter =
                AdvanceHistoryAdapter(transactions)
        }
    }
}