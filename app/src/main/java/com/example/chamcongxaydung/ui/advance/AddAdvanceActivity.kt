package com.example.chamcongxaydung.ui.advance

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.data.entity.AdvanceTransaction
import com.example.chamcongxaydung.databinding.ActivityAddAdvanceBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import android.text.Editable
import android.text.TextWatcher
import java.text.DecimalFormat

class AddAdvanceActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddAdvanceBinding
    private var workerId = -1
    private var selectedDate = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddAdvanceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        workerId = intent.getIntExtra("workerId", -1)

        if (workerId == -1) {
            Toast.makeText(
                this,
                "Không tìm thấy công nhân",
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        loadWorkerInfo()
        formatMoneyInput()
        initCurrentDate()

        binding.layoutDatePicker.setOnClickListener {
            showDatePicker()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnConfirm.setOnClickListener {
            saveAdvance()
        }
    }

    private fun loadWorkerInfo() {

        lifecycleScope.launch {

            val worker =
                AppDatabaseProvider
                    .getDatabase(this@AddAdvanceActivity)
                    .workerDao()
                    .getWorkerById(workerId)

            worker?.let {

                binding.tvWorkerName.text =
                    it.fullName

                binding.tvWorkerRole.text =
                    it.workerType
            }
        }
    }

    private fun initCurrentDate() {

        val formatter =
            SimpleDateFormat(
                "dd/MM/yyyy",
                Locale.getDefault()
            )

        selectedDate =
            formatter.format(System.currentTimeMillis())

        binding.tvSelectedDate.text =
            selectedDate
    }

    private fun showDatePicker() {

        val calendar =
            Calendar.getInstance()

        DatePickerDialog(
            this,
            { _, year, month, day ->

                selectedDate =
                    String.format(
                        "%02d/%02d/%d",
                        day,
                        month + 1,
                        year
                    )

                binding.tvSelectedDate.text =
                    selectedDate
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun saveAdvance() {
        val amountText =
            binding.edtAmount.text
                .toString()
                .trim()

        if (amountText.isEmpty()) {

            Toast.makeText(
                this,
                "Vui lòng nhập số tiền",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val amount =
            amountText
                .replace(",", "")
                .replace(".", "")
                .toDouble()

        lifecycleScope.launch {
            AppDatabaseProvider
                .getDatabase(this@AddAdvanceActivity)
                .advanceTransactionDao()
                .insertTransaction(
                    AdvanceTransaction(
                        workerId = workerId,
                        amount = amount,
                        date = selectedDate,
                        type = "Ứng tiền",
                        note = ""
                    )
                )

            Toast.makeText(
                this@AddAdvanceActivity,
                "Lập phiếu thành công",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }

    private fun formatMoneyInput() {
        binding.edtAmount.addTextChangedListener(object : TextWatcher {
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

                if (isFormatting || s.isNullOrEmpty()) {
                    return
                }

                isFormatting = true

                try {

                    val cleanString = s.toString()
                        .replace(",", "")
                        .replace(".", "")

                    if (cleanString.isNotEmpty()) {

                        val formatted = DecimalFormat("#,###")
                            .format(cleanString.toLong())

                        binding.edtAmount.setText(formatted)

                        binding.edtAmount.setSelection(
                            formatted.length
                        )
                    }

                } catch (e: Exception) {
                    e.printStackTrace()
                }

                isFormatting = false
            }
        })
    }

}