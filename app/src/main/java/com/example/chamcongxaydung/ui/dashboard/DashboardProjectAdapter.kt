package com.example.chamcongxaydung.ui.dashboard

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.chamcongxaydung.data.entity.Project
import com.example.chamcongxaydung.databinding.ItemPprojectBinding
import com.example.chamcongxaydung.ui.project.ProjectDetailActivity

class DashboardProjectAdapter(
    private val projects: List<Project>
) : RecyclerView.Adapter<DashboardProjectAdapter.ViewHolder>() {

    inner class ViewHolder(
        val binding: ItemPprojectBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding =
            ItemPprojectBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return projects.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val project = projects[position]

        holder.binding.tvProjectName.text =
            project.projectName

        holder.binding.tvWorkerCount.text =
            "Hoạt động"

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