package com.example.chamcongxaydung.ui.attendance

import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.data.entity.Attendance
import com.example.chamcongxaydung.databinding.FragmentAttendanceBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.time.LocalDate

class AttendanceFragment : Fragment() {

    private var _binding: FragmentAttendanceBinding? = null
    private val binding get() = _binding!!
    private lateinit var attendanceAdapter: AttendanceAdapter
    private var selectedDate = LocalDate.now()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentAttendanceBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvAttendance.layoutManager =
            LinearLayoutManager(requireContext())

        loadWorkers()

        binding.btnSaveAttendance.setOnClickListener {
            if (::attendanceAdapter.isInitialized) {
                saveAttendance()
            }
        }
    }

    private fun loadWorkers() {

        lifecycleScope.launch {

            val workers =
                AppDatabaseProvider
                    .getDatabase(requireContext())
                    .workerDao()
                    .getAllWorkers()

            val attendanceList =
                workers.map {

                    AttendanceItem(
                        workerId = it.id,
                        workerName = it.fullName,
                        workerType = it.workerType
                    )
                }

            attendanceAdapter =
                AttendanceAdapter(
                    attendanceList.toMutableList()
                )

            binding.rvAttendance.adapter =
                attendanceAdapter
        }
    }

    private fun saveAttendance() {

        lifecycleScope.launch {

            try {

                val currentDate =
                    SimpleDateFormat(
                        "yyyy-MM-dd",
                        Locale.getDefault()
                    ).format(Date())

                attendanceAdapter
                    .getAttendanceList()
                    .forEach { item ->

                        val attendance =
                            Attendance(
                                workerId = item.workerId,
                                date = currentDate,
                                status = item.status
                            )

                        AppDatabaseProvider
                            .getDatabase(requireContext())
                            .attendanceDao()
                            .insert(attendance)
                    }

                Toast.makeText(
                    requireContext(),
                    "Lưu chấm công thành công",
                    Toast.LENGTH_SHORT
                ).show()

            } catch (e: Exception) {

                Toast.makeText(
                    requireContext(),
                    e.message ?: "Có lỗi xảy ra",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun updateMonthText() {

        val month =
            selectedDate.monthValue

        val year =
            selectedDate.year

        binding.txtMonth.text =
            "Tháng $month, $year"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}