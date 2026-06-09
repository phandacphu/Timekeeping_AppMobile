package com.example.chamcongxaydung.ui.advance

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.databinding.FragmentAdvanceBinding
import kotlinx.coroutines.launch

class AdvanceFragment : Fragment() {

    private var _binding: FragmentAdvanceBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding =
            FragmentAdvanceBinding.inflate(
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

        loadWorkers()

    }

    override fun onResume() {
        super.onResume()

        loadWorkers()
    }

    private fun loadWorkers() {

        lifecycleScope.launch {

            val db =
                AppDatabaseProvider
                    .getDatabase(requireContext())

            val workers =
                db.workerDao()
                    .getAllWorkers()

            val displayList =
                workers.map { worker ->

                    AdvanceDisplay(
                        worker = worker,
                        totalAdvance =
                            db.advanceTransactionDao()
                                .getTotalAdvance(worker.id)
                                ?: 0.0,

                        lastDate =
                            db.advanceTransactionDao()
                                .getLastAdvanceDate(worker.id)
                    )
                }

            binding.rvAdvancePayment.layoutManager =
                LinearLayoutManager(requireContext())

            binding.rvAdvancePayment.adapter =
                AdvanceAdapter(
                    displayList
                ) { worker ->

                    val intent = Intent(
                        requireContext(),
                        DetailAdvanceActivity::class.java
                    )

                    intent.putExtra(
                        "workerId",
                        worker.id
                    )

                    startActivity(intent)
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}