package com.example.chamcongxaydung.ui.attendance

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.chamcongxaydung.databinding.ItemAttendanceWorkerBinding
import android.graphics.Color

class AttendanceAdapter(
    private val items: MutableList<AttendanceItem>
) : RecyclerView.Adapter<AttendanceAdapter.ViewHolder>() {

    inner class ViewHolder(
        val binding: ItemAttendanceWorkerBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding =
            ItemAttendanceWorkerBinding.inflate(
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

        holder.binding.tvWorkerName.text =
            item.workerName

        holder.binding.tvWorkerRole.text =
            item.workerType

        updateButtons(holder, item)

        holder.binding.btnPresent.setOnClickListener {

            item.status = "PRESENT"

            notifyItemChanged(position)
        }

        holder.binding.btnAbsent.setOnClickListener {

            item.status = "ABSENT"

            notifyItemChanged(position)
        }

        holder.binding.btnHalfDay.setOnClickListener {

            item.status = "HALF"

            notifyItemChanged(position)
        }
    }

    private fun updateButtons(
        holder: ViewHolder,
        item: AttendanceItem
    ) {
        holder.binding.btnPresent.apply {
            setBackgroundColor(Color.WHITE)
            setTextColor(Color.parseColor("#555555"))
            strokeColor = android.content.res.ColorStateList.valueOf(
                Color.parseColor("#DCDCDC")
            )
            iconTint = android.content.res.ColorStateList.valueOf(
                Color.parseColor("#555555")
            )
        }

        holder.binding.btnAbsent.apply {
            setBackgroundColor(Color.WHITE)
            setTextColor(Color.parseColor("#555555"))
            strokeColor = android.content.res.ColorStateList.valueOf(
                Color.parseColor("#DCDCDC")
            )
            iconTint = android.content.res.ColorStateList.valueOf(
                Color.parseColor("#555555")
            )
        }

        holder.binding.btnHalfDay.apply {
            setBackgroundColor(Color.WHITE)
            setTextColor(Color.parseColor("#555555"))
            strokeColor = android.content.res.ColorStateList.valueOf(
                Color.parseColor("#DCDCDC")
            )
            iconTint = android.content.res.ColorStateList.valueOf(
                Color.parseColor("#555555")
            )
        }
        when (item.status) {

            "PRESENT" -> {

                holder.binding.btnPresent.apply {
                    setBackgroundColor(
                        Color.parseColor("#4CAF50")
                    )

                    setTextColor(Color.WHITE)

                    strokeColor =
                        android.content.res.ColorStateList.valueOf(
                            Color.parseColor("#4CAF50")
                        )

                    iconTint =
                        android.content.res.ColorStateList.valueOf(
                            Color.WHITE
                        )
                }
            }

            "ABSENT" -> {

                holder.binding.btnAbsent.apply {
                    setBackgroundColor(
                        Color.parseColor("#F44336")
                    )

                    setTextColor(Color.WHITE)

                    strokeColor =
                        android.content.res.ColorStateList.valueOf(
                            Color.parseColor("#F44336")
                        )

                    iconTint =
                        android.content.res.ColorStateList.valueOf(
                            Color.WHITE
                        )
                }
            }

            "HALF" -> {

                holder.binding.btnHalfDay.apply {
                    setBackgroundColor(
                        Color.parseColor("#FFC107")
                    )

                    setTextColor(Color.BLACK)

                    strokeColor =
                        android.content.res.ColorStateList.valueOf(
                            Color.parseColor("#FFC107")
                        )

                    iconTint =
                        android.content.res.ColorStateList.valueOf(
                            Color.BLACK
                        )
                }
            }

            "NONE" -> {
                // giữ nguyên màu mặc định
            }
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

    fun getAttendanceList(): List<AttendanceItem> {
        return items
    }
}