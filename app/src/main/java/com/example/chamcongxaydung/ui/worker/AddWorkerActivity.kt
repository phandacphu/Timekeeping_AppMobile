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
import com.example.chamcongxaydung.databinding.ActivityAddWorkerBinding
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

class AddWorkerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddWorkerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddWorkerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupWorkerTypeDropdown()
        setupSalaryFormatter()
        setupListeners()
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
        binding.edtType.setText("Thợ phụ", false)
    }

    private fun setupSalaryFormatter() {

        binding.edtSalary.addTextChangedListener(object : TextWatcher {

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

            override fun afterTextChanged(s: Editable?) {

                if (isFormatting) return

                val text = s.toString()

                if (text.isEmpty()) return

                isFormatting = true

                try {

                    val cleanText = text.replace(",", "")

                    val number = cleanText.toLong()

                    val formatted = NumberFormat
                        .getNumberInstance(Locale.US)
                        .format(number)

                    binding.edtSalary.setText(formatted)
                    binding.edtSalary.setSelection(formatted.length)

                } catch (_: Exception) {
                }

                isFormatting = false
            }
        })
    }

    private fun setupListeners() {

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnSave.setOnClickListener {
            saveWorker()
        }
    }

    private fun saveWorker() {

        val name = binding.edtName.text.toString().trim()

        val phone = binding.edtPhone.text.toString().trim()

        val type = binding.edtType.text.toString().trim()

        val salary = binding.edtSalary.text
            .toString()
            .replace(",", "")
            .toDoubleOrNull()

        when {

            name.isEmpty() -> {
                binding.edtName.error = "Vui lòng nhập họ tên"
                return
            }

            !phone.matches(Regex("^\\d{10}$")) -> {
                binding.edtPhone.error =
                    "Số điện thoại phải gồm đúng 10 số"
                return
            }

            salary == null || salary <= 0 -> {
                binding.edtSalary.error =
                    "Vui lòng nhập mức lương hợp lệ"
                return
            }
        }

        val worker = Worker(
            fullName = name,
            phone = phone,
            address = "",
            workerType = type,
            salaryPerDay = salary
        )

        lifecycleScope.launch {

            try {

                AppDatabaseProvider
                    .getDatabase(this@AddWorkerActivity)
                    .workerDao()
                    .insert(worker)

                Toast.makeText(
                    this@AddWorkerActivity,
                    "Thêm thợ thành công",
                    Toast.LENGTH_SHORT
                ).show()

                finish()

            } catch (e: Exception) {

                Toast.makeText(
                    this@AddWorkerActivity,
                    "Lỗi: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}