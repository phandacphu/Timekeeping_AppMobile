package com.example.chamcongxaydung.ui.project

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.chamcongxaydung.data.entity.Project
import com.example.chamcongxaydung.databinding.ItemProjectBinding

class ProjectAdapter(
    private val projects: List<Project>
) : RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder>() {

    inner class ProjectViewHolder(
        val binding: ItemProjectBinding
    ) : RecyclerView.ViewHolder(binding.root)



    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProjectViewHolder {

        val binding =
            ItemProjectBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return ProjectViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return projects.size
    }

    override fun onBindViewHolder(
        holder: ProjectViewHolder,
        position: Int
    ) {

        val project = projects[position]

        holder.binding.tvProjectName.text =
            project.projectName

        holder.binding.tvOwner.text =
            "Chủ đầu tư: ${project.ownerName}"

        holder.binding.tvAddress.text =
            "Địa chỉ: ${project.address}"

        holder.binding.root.setOnClickListener {

            val intent =
                Intent(
                    holder.itemView.context,
                    ProjectDetailActivity::class.java
                )

            intent.putExtra(
                "PROJECT_ID",
                project.id
            )

            holder.itemView.context.startActivity(intent)
        }
    }
}