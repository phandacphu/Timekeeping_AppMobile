package com.example.chamcongxaydung.ui.project

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.databinding.ActivityProjectDetailBinding
import kotlinx.coroutines.launch

class ProjectDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProjectDetailBinding

    private var projectId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityProjectDetailBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        projectId =
            intent.getIntExtra(
                "PROJECT_ID",
                -1
            )

        loadProject()

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnDelete.setOnClickListener {
            deleteProject()
        }
    }

    private fun loadProject() {

        lifecycleScope.launch {

            val project =
                AppDatabaseProvider
                    .getDatabase(this@ProjectDetailActivity)
                    .projectDao()
                    .getProjectById(projectId)

            if (project != null) {

                binding.txtProjectName.text =
                    project.projectName

                binding.txtOwnerName.text =
                    project.ownerName

                binding.txtAddress.text =
                    project.address
            }
        }
    }

    private fun deleteProject() {

        lifecycleScope.launch {

            val project =
                AppDatabaseProvider
                    .getDatabase(this@ProjectDetailActivity)
                    .projectDao()
                    .getProjectById(projectId)

            if (project != null) {

                AppDatabaseProvider
                    .getDatabase(this@ProjectDetailActivity)
                    .projectDao()
                    .delete(project)

                Toast.makeText(
                    this@ProjectDetailActivity,
                    "Đã xóa công trình",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
        }
    }
}