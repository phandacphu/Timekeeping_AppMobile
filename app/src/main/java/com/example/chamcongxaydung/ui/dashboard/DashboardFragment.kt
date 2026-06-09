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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}