package com.example.chamcongxaydung.ui.attendance

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.data.entity.Attendance
import com.example.chamcongxaydung.databinding.FragmentAttendanceBinding
import com.example.chamcongxaydung.ui.attendance.adapter.WeekDayAdapter
import com.example.chamcongxaydung.ui.attendance.model.WeekDay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AttendanceFragment : Fragment() {
    private var _binding: FragmentAttendanceBinding? = null
    private val binding get() = _binding!!
    private lateinit var attendanceAdapter: AttendanceAdapter
    private lateinit var weekDayAdapter: WeekDayAdapter
    private var selectedDate = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding =
            FragmentAttendanceBinding.inflate(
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
        super.onViewCreated(
            view,
            savedInstanceState
        )

        binding.rvAttendance.layoutManager =
            LinearLayoutManager(requireContext())

        loadWeekDays()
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

            loadAttendanceByDate(selectedDate)
        }
    }

    private fun loadAttendanceByDate(
        date: String
    ) {

        if (!::attendanceAdapter.isInitialized) {
            return
        }

        lifecycleScope.launch {

            val attendanceRecords =
                AppDatabaseProvider
                    .getDatabase(requireContext())
                    .attendanceDao()
                    .getAttendanceByDate(date)

            attendanceAdapter
                .getAttendanceList()
                .forEach { worker ->

                    worker.status = "NONE"

                    val record =
                        attendanceRecords.find {

                            it.workerId ==
                                    worker.workerId
                        }

                    if (record != null) {

                        worker.status =
                            record.status
                    }
                }

            attendanceAdapter.notifyDataSetChanged()
        }
    }

    private fun loadWeekDays() {

        val weekDays = mutableListOf<WeekDay>()

        val calendar = Calendar.getInstance()

        // Lưu lại ngày hiện tại
        val currentDate =
            SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.getDefault()
            ).format(calendar.time)

        // Đưa calendar về Thứ 2 đầu tuần
        calendar.firstDayOfWeek = Calendar.MONDAY
        calendar.set(
            Calendar.DAY_OF_WEEK,
            Calendar.MONDAY
        )

        val dayNames = listOf(
            "T2",
            "T3",
            "T4",
            "T5",
            "T6",
            "T7",
            "CN"
        )

        for (i in 0..6) {

            val dayNumber =
                SimpleDateFormat(
                    "dd",
                    Locale.getDefault()
                ).format(calendar.time)

            val fullDate =
                SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.getDefault()
                ).format(calendar.time)

            weekDays.add(
                WeekDay(
                    dayName = dayNames[i],
                    dayNumber = dayNumber,
                    fullDate = fullDate,
                    isSelected = fullDate == currentDate
                )
            )

            calendar.add(
                Calendar.DAY_OF_MONTH,
                1
            )
        }

        // Chọn mặc định là ngày hôm nay
        selectedDate = currentDate

        binding.txtSelectedDate.text =
            convertDateToVietnamese(
                selectedDate
            )

        weekDayAdapter =
            WeekDayAdapter(
                weekDays
            ) { day ->

                selectedDate = day.fullDate

                binding.txtSelectedDate.text =
                    convertDateToVietnamese(
                        selectedDate
                    )

                loadAttendanceByDate(
                    selectedDate
                )
            }

        binding.rvWeekDays.layoutManager =
            LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )

        binding.rvWeekDays.adapter =
            weekDayAdapter
    }

    private fun convertDateToVietnamese(
        dateString: String
    ): String {

        return try {

            val inputFormat =
                SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.getDefault()
                )

            val date =
                inputFormat.parse(
                    dateString
                )

            val calendar =
                Calendar.getInstance()

            calendar.time = date!!

            val dayOfWeek =
                when (
                    calendar.get(
                        Calendar.DAY_OF_WEEK
                    )
                ) {
                    Calendar.MONDAY -> "Thứ 2"
                    Calendar.TUESDAY -> "Thứ 3"
                    Calendar.WEDNESDAY -> "Thứ 4"
                    Calendar.THURSDAY -> "Thứ 5"
                    Calendar.FRIDAY -> "Thứ 6"
                    Calendar.SATURDAY -> "Thứ 7"
                    else -> "Chủ nhật"
                }

            val outputFormat =
                SimpleDateFormat(
                    "dd/MM/yyyy",
                    Locale.getDefault()
                )

            "$dayOfWeek, ${outputFormat.format(date)}"

        } catch (e: Exception) {

            dateString
        }
    }

    private fun saveAttendance() {

        lifecycleScope.launch {

            try {

                AppDatabaseProvider
                    .getDatabase(requireContext())
                    .attendanceDao()
                    .deleteAttendanceByDate(
                        selectedDate
                    )

                attendanceAdapter
                    .getAttendanceList()
                    .forEach { item ->

                        val attendance =
                            Attendance(
                                workerId = item.workerId,
                                date = selectedDate,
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}