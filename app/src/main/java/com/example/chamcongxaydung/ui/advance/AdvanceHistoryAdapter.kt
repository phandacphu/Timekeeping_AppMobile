package com.example.chamcongxaydung.ui.advance

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.chamcongxaydung.data.entity.AdvanceTransaction
import com.example.chamcongxaydung.databinding.ItemAddAdvanceBinding
import java.text.DecimalFormat

class AdvanceHistoryAdapter(
    private val transactions: List<AdvanceTransaction>
) : RecyclerView.Adapter<AdvanceHistoryAdapter.ViewHolder>() {

    inner class ViewHolder(
        val binding: ItemAddAdvanceBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding =
            ItemAddAdvanceBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return ViewHolder(binding)
    }

    override fun getItemCount(): Int =
        transactions.size

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val item = transactions[position]

        holder.binding.tvTransactionType.text =
            item.type.uppercase()

        holder.binding.tvTransactionDate.text =
            item.date

        holder.binding.tvTransactionAmount.text =
            "- " +
                    DecimalFormat("#,###")
                        .format(item.amount) +
                    " VNĐ"
    }
}