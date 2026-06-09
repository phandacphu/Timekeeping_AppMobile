package com.example.chamcongxaydung.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chamcongxaydung.R
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.databinding.FragmentDashboardBinding
import kotlinx.coroutines.launch
import androidx.appcompat.app.AlertDialog

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentDashboardBinding.inflate(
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

        loadCurrentDate()
        loadDashboard()
        loadProjects()

        binding.txtAllProjects.setOnClickListener {

            findNavController().navigate(
                R.id.projectFragment
            )
        }
    }

    private fun loadProjects() {

        lifecycleScope.launch {

            val projects =
                AppDatabaseProvider
                    .getDatabase(requireContext())
                    .projectDao()
                    .getAllProjects()

            binding.txtTotalProjects.text =
                projects.size.toString()

            binding.txtTotalProjectsHeader.text =
                projects.size.toString()

            binding.rvProjects.layoutManager =
                LinearLayoutManager(
                    requireContext(),
                    LinearLayoutManager.VERTICAL,
                    false
                )

            binding.rvProjects.adapter =
                DashboardProjectAdapter(projects)
        }
    }

    private fun loadDashboard() {

        lifecycleScope.launch {

            val db =
                AppDatabaseProvider
                    .getDatabase(requireContext())

            val totalWorkers =
                db.workerDao()
                    .getTotalWorkers()

            val today =
                java.text.SimpleDateFormat(
                    "yyyy-MM-dd",
                    java.util.Locale.getDefault()
                ).format(System.currentTimeMillis())

            val attendanceList =
                db.attendanceDao()
                    .getAttendanceByDate(today)

            val checkedWorkers =
                attendanceList
                    .map { it.workerId }
                    .distinct()

            val checkedCount =
                checkedWorkers.size

            val notCheckedCount =
                totalWorkers - checkedCount

            binding.txtTotalWorkers.text =
                totalWorkers.toString()

            binding.txtAttendanceToday.text =
                "$checkedCount / $totalWorkers công nhân"

            when {

                totalWorkers == 0 -> {

                    binding.txtAbsentToday.text =
                        "Chưa có công nhân"

                    binding.txtAbsentToday.setOnClickListener(null)
                }

                checkedCount == 0 -> {

                    binding.txtAbsentToday.text =
                        "Chưa chấm công hôm nay"

                    binding.txtAbsentToday.setOnClickListener {

                        showUncheckedWorkers(today)
                    }
                }

                checkedCount == totalWorkers -> {

                    binding.txtAbsentToday.text =
                        "Đã chấm công đầy đủ"

                    binding.txtAbsentToday.setOnClickListener(null)
                }

                else -> {

                    binding.txtAbsentToday.text =
                        "Còn $notCheckedCount người chưa chấm công"

                    binding.txtAbsentToday.setOnClickListener {

                        showUncheckedWorkers(today)
                    }
                }
            }
        }
    }

    private fun loadCurrentDate() {

        val calendar = java.util.Calendar.getInstance()

        val thu = when (calendar.get(java.util.Calendar.DAY_OF_WEEK)) {
            java.util.Calendar.MONDAY -> "Thứ Hai"
            java.util.Calendar.TUESDAY -> "Thứ Ba"
            java.util.Calendar.WEDNESDAY -> "Thứ Tư"
            java.util.Calendar.THURSDAY -> "Thứ Năm"
            java.util.Calendar.FRIDAY -> "Thứ Sáu"
            java.util.Calendar.SATURDAY -> "Thứ Bảy"
            else -> "Chủ Nhật"
        }

        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        val month = calendar.get(java.util.Calendar.MONTH) + 1
        val year = calendar.get(java.util.Calendar.YEAR)

        binding.txtCurrentDate.text =
            "$thu, $day Tháng $month, $year"
    }

    private fun showUncheckedWorkers(
        date: String
    ) {

        lifecycleScope.launch {

            val workers =
                AppDatabaseProvider
                    .getDatabase(requireContext())
                    .workerDao()
                    .getUncheckedWorkers(date)

            if (workers.isEmpty()) {

                AlertDialog.Builder(requireContext())
                    .setTitle("Thông báo")
                    .setMessage("Đã chấm công đầy đủ.")
                    .setPositiveButton("OK", null)
                    .show()

                return@launch
            }

            val message =
                workers.joinToString("\n") {

                    "• ${it.fullName}"
                }

            AlertDialog.Builder(requireContext())
                .setTitle("Chưa chấm công hôm nay")
                .setMessage(message)
                .setPositiveButton("Đóng", null)
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}