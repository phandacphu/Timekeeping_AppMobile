package com.example.chamcongxaydung.ui.attendance.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.chamcongxaydung.databinding.ItemWeekDayBinding
import com.example.chamcongxaydung.ui.attendance.model.WeekDay

class WeekDayAdapter(
    private val items: MutableList<WeekDay>,
    private val onDayClick: (WeekDay) -> Unit
) : RecyclerView.Adapter<WeekDayAdapter.ViewHolder>() {

    inner class ViewHolder(
        val binding: ItemWeekDayBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding =
            ItemWeekDayBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val item = items[position]

        holder.binding.tvDayName.text =
            item.dayName

        holder.binding.tvDayNumber.text =
            item.dayNumber

        if (item.isSelected) {

            holder.binding.root.setCardBackgroundColor(
                Color.parseColor("#003366")
            )

            holder.binding.tvDayName.setTextColor(
                Color.WHITE
            )

            holder.binding.tvDayNumber.setTextColor(
                Color.WHITE
            )

        } else {

            holder.binding.root.setCardBackgroundColor(
                Color.WHITE
            )

            holder.binding.tvDayName.setTextColor(
                Color.parseColor("#888888")
            )

            holder.binding.tvDayNumber.setTextColor(
                Color.parseColor("#222222")
            )
        }

        holder.binding.root.setOnClickListener {

            items.forEach {
                it.isSelected = false
            }

            item.isSelected = true

            notifyDataSetChanged()

            onDayClick(item)
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }
}