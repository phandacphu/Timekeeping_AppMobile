package com.example.chamcongxaydung.ui.project

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.chamcongxaydung.data.database.AppDatabaseProvider
import com.example.chamcongxaydung.data.entity.Project
import com.example.chamcongxaydung.databinding.ActivityAddProjectBinding
import kotlinx.coroutines.launch

class AddProjectActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddProjectBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityAddProjectBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnSubmit.setOnClickListener {
            saveProject()
        }
    }

    private fun saveProject() {

        val projectName =
            binding.edtProjectName.text.toString()

        val ownerName =
            binding.edtOwnerName.text.toString()

        val address =
            binding.edtAddress.text.toString()

        if (
            projectName.isEmpty() ||
            ownerName.isEmpty() ||
            address.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Vui lòng nhập đầy đủ thông tin",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        lifecycleScope.launch {

            AppDatabaseProvider
                .getDatabase(this@AddProjectActivity)
                .projectDao()
                .insert(
                    Project(
                        projectName = projectName,
                        ownerName = ownerName,
                        address = address
                    )
                )

            Toast.makeText(
                this@AddProjectActivity,
                "Thêm công trình thành công",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}