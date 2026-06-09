package com.example.chamcongxaydung.ui.advance

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.chamcongxaydung.data.entity.Worker
import com.example.chamcongxaydung.databinding.ItemAdvanceBinding
import java.text.DecimalFormat

class AdvanceAdapter(
    private val items: List<AdvanceDisplay>,
    private val onClick: (Worker) -> Unit
) : RecyclerView.Adapter<AdvanceAdapter.ViewHolder>() {

    class ViewHolder(
        val binding: ItemAdvanceBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemAdvanceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item = items[position]
        val worker = item.worker

        holder.binding.tvWorkerName.text = worker.fullName
        holder.binding.tvWorkerRole.text = worker.workerType

        holder.binding.rootItem.setOnClickListener {
            onClick(worker)
        }

        holder.binding.tvAdvanceAmount.text = DecimalFormat("#,###")
            .format(item.totalAdvance)

        holder.binding.tvLastPaymentDate.text = if (item.lastDate.isNullOrEmpty()) {
            "Tạm ứng ngày: Chưa có"
        } else {
            "Tạm ứng ngày: ${item.lastDate}"
        }
    }
}
