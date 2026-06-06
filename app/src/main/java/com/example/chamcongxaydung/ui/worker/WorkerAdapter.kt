package com.example.chamcongxaydung.ui.worker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.chamcongxaydung.data.entity.Worker
import com.example.chamcongxaydung.databinding.ItemWorkerBinding
import java.text.NumberFormat
import java.util.Locale

class WorkerAdapter(
    private val onItemClick: (Worker) -> Unit
) : RecyclerView.Adapter<WorkerAdapter.WorkerViewHolder>() {

    private var workers = mutableListOf<Worker>()

    inner class WorkerViewHolder(
        val binding: ItemWorkerBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WorkerViewHolder {

        val binding = ItemWorkerBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return WorkerViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: WorkerViewHolder,
        position: Int
    ) {

        val worker = workers[position]

        holder.binding.txtName.text =
            worker.fullName

        holder.binding.txtType.text =
            worker.workerType

        val salaryFormatted =
            NumberFormat.getNumberInstance(Locale.US)
                .format(worker.salaryPerDay)

        holder.binding.txtSalary.text =
            "$salaryFormatted VNĐ/ngày"

        holder.itemView.setOnClickListener {
            onItemClick(worker)
        }
    }

    override fun getItemCount(): Int {
        return workers.size
    }

    fun updateData(newList: List<Worker>) {

        workers.clear()
        workers.addAll(newList)

        notifyDataSetChanged()
    }
}