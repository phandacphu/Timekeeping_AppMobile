package com.example.chamcongxaydung.ui.worker

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.data.entity.Worker
import com.example.chamcongxaydung.databinding.FragmentWorkerBinding
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class WorkerFragment : Fragment() {

    private var _binding: FragmentWorkerBinding? = null
    private val binding get() = _binding!!

    private lateinit var workerAdapter: WorkerAdapter

    private var workerList = mutableListOf<Worker>()

    private var currentFilter = "ALL"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentWorkerBinding.inflate(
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

        binding.rvWorkers.layoutManager =
            LinearLayoutManager(requireContext())

        workerAdapter = WorkerAdapter { worker ->

            val intent =
                Intent(
                    requireContext(),
                    WorkerDetailActivity::class.java
                )

            intent.putExtra(
                "worker_id",
                worker.id
            )

            startActivity(intent)
        }

        binding.rvWorkers.adapter =
            workerAdapter

        setupSearch()
        setupFilter()
        setupAddButton()

        loadWorkers()
    }

    override fun onResume() {
        super.onResume()

        loadWorkers()
    }

    private fun setupAddButton() {

        binding.fabAdd.setOnClickListener {

            startActivity(
                Intent(
                    requireContext(),
                    AddWorkerActivity::class.java
                )
            )
        }
    }

    private fun loadWorkers() {

        lifecycleScope.launch {

            workerList = AppDatabaseProvider
                .getDatabase(requireContext())
                .workerDao()
                .getAllWorkers()
                .toMutableList()

            applyFilterAndSearch()
        }
    }

    private fun setupSearch() {

        binding.edtSearch.addTextChangedListener(
            object : TextWatcher {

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

                    applyFilterAndSearch()
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
                }
            }
        )
    }

    private fun setupFilter() {

        binding.btnAll.setOnClickListener {

            currentFilter = "ALL"

            applyFilterAndSearch()
        }

        binding.btnMain.setOnClickListener {

            currentFilter = "MAIN"

            applyFilterAndSearch()
        }

        binding.btnSub.setOnClickListener {

            currentFilter = "SUB"

            applyFilterAndSearch()
        }
    }

    private fun applyFilterAndSearch() {

        val keyword =
            binding.edtSearch.text
                .toString()
                .trim()
                .lowercase()

        var filteredList = workerList.toList()

        filteredList = when (currentFilter) {

            "MAIN" -> {
                filteredList.filter {
                    it.workerType == "Thợ chính"
                }
            }

            "SUB" -> {
                filteredList.filter {
                    it.workerType == "Thợ phụ"
                }
            }

            else -> filteredList
        }

        filteredList =
            filteredList.filter {

                it.fullName
                    .lowercase()
                    .contains(keyword)
            }

        binding.txtTitle.text =
            "Danh sách nhân công (${filteredList.size})"

        workerAdapter.updateData(
            filteredList
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}