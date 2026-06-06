package com.example.chamcongxaydung.ui.worker

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.data.entity.Worker
import com.example.chamcongxaydung.databinding.ActivityWorkerDetailBinding
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import androidx.appcompat.app.AlertDialog

class WorkerDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWorkerDetailBinding

    private var workerId = 0

    private var currentWorker: Worker? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityWorkerDetailBinding.inflate(layoutInflater)

        setContentView(binding.root)

        workerId =
            intent.getIntExtra(
                "worker_id",
                0
            )

        setupWorkerTypeDropdown()
        setupSalaryFormatter()

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnSave.setOnClickListener {
            updateWorker()
        }

        binding.btnDeleteWorker.setOnClickListener {
            deleteWorker()
        }

        loadWorker()
    }

    private fun setupWorkerTypeDropdown() {

        val workerTypes = listOf(
            "Thợ chính",
            "Thợ phụ"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            workerTypes
        )

        binding.edtType.setAdapter(adapter)
    }

    private fun setupSalaryFormatter() {

        binding.edtSalary.addTextChangedListener(
            object : TextWatcher {

                private var isFormatting = false

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {

                    if (isFormatting) return

                    val text = s.toString()

                    if (text.isEmpty()) return

                    isFormatting = true

                    try {

                        val cleanText =
                            text.replace(",", "")

                        val number =
                            cleanText.toLong()

                        val formatted =
                            NumberFormat
                                .getNumberInstance(Locale.US)
                                .format(number)

                        binding.edtSalary.setText(
                            formatted
                        )

                        binding.edtSalary.setSelection(
                            formatted.length
                        )

                    } catch (_: Exception) {
                    }

                    isFormatting = false
                }
            }
        )
    }

    private fun loadWorker() {

        lifecycleScope.launch {

            val worker =
                AppDatabaseProvider
                    .getDatabase(this@WorkerDetailActivity)
                    .workerDao()
                    .getWorkerById(workerId)

            worker?.let {

                currentWorker = it

                binding.edtName.setText(
                    it.fullName
                )

                binding.edtPhone.setText(
                    it.phone
                )

                binding.edtType.setText(
                    it.workerType,
                    false
                )

                val salaryFormatted =
                    NumberFormat
                        .getNumberInstance(Locale.US)
                        .format(it.salaryPerDay)

                binding.edtSalary.setText(
                    salaryFormatted
                )
            }
        }
    }

    private fun updateWorker() {

        val name =
            binding.edtName.text.toString().trim()

        val phone =
            binding.edtPhone.text.toString().trim()

        val type =
            binding.edtType.text.toString().trim()

        val salary =
            binding.edtSalary.text
                .toString()
                .replace(",", "")
                .trim()
                .toDoubleOrNull()

        when {

            name.isEmpty() -> {

                binding.edtName.error =
                    "Vui lòng nhập họ tên"

                return
            }

            !phone.matches(
                Regex("^\\d{10}$")
            ) -> {

                binding.edtPhone.error =
                    "Số điện thoại phải gồm đúng 10 số"

                return
            }

            salary == null || salary <= 0 -> {

                binding.edtSalary.error =
                    "Mức lương không hợp lệ"

                return
            }
        }

        lifecycleScope.launch {

            val worker =
                Worker(
                    id = workerId,
                    fullName = name,
                    phone = phone,
                    address = "",
                    workerType = type,
                    salaryPerDay = salary
                )

            AppDatabaseProvider
                .getDatabase(this@WorkerDetailActivity)
                .workerDao()
                .update(worker)

            Toast.makeText(
                this@WorkerDetailActivity,
                "Cập nhật thành công",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }

    private fun deleteWorker() {

        AlertDialog.Builder(this)
            .setTitle("Xóa công nhân")
            .setMessage(
                "Bạn có chắc muốn xóa công nhân này không?"
            )
            .setPositiveButton("Xóa") { _, _ ->

                lifecycleScope.launch {

                    currentWorker?.let {

                        AppDatabaseProvider
                            .getDatabase(
                                this@WorkerDetailActivity
                            )
                            .workerDao()
                            .delete(it)

                        Toast.makeText(
                            this@WorkerDetailActivity,
                            "Đã xóa công nhân",
                            Toast.LENGTH_SHORT
                        ).show()

                        finish()
                    }
                }
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}