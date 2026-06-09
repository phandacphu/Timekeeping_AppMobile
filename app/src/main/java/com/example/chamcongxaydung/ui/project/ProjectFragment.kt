package com.example.chamcongxaydung.ui.project

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.databinding.FragmentProjectBinding
import kotlinx.coroutines.launch

class ProjectFragment : Fragment() {

    private var _binding: FragmentProjectBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding =
            FragmentProjectBinding.inflate(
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

        binding.rvProjects.layoutManager =
            LinearLayoutManager(requireContext())

        loadProjects()

        binding.fabAdd.setOnClickListener {

            startActivity(
                Intent(
                    requireContext(),
                    AddProjectActivity::class.java
                )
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

            binding.txtCount.text =
                "${projects.size} công trình"

            binding.rvProjects.adapter =
                ProjectAdapter(projects)
        }
    }

    override fun onResume() {
        super.onResume()

        loadProjects()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}