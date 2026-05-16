package com.medcard.system.ui.adapter

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.medcard.system.R
import com.medcard.system.model.LabResult
import java.text.SimpleDateFormat
import java.util.Locale

class LabResultAdapter(
    private val onDeleteClick: ((LabResult) -> Unit)? = null
) : ListAdapter<LabResult, LabResultAdapter.LabResultViewHolder>(LabResultDiffCallback()) {

    private val dateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LabResultViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lab_result, parent, false)
        return LabResultViewHolder(view)
    }

    override fun onBindViewHolder(holder: LabResultViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class LabResultViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val statusIndicator: View = itemView.findViewById(R.id.statusIndicator)
        private val tvTestName: TextView = itemView.findViewById(R.id.tvTestName)
        private val tvDate: TextView = itemView.findViewById(R.id.tvLabDate)
        private val tvResult: TextView = itemView.findViewById(R.id.tvResult)
        private val tvReference: TextView = itemView.findViewById(R.id.tvReference)
        private val tvLaboratory: TextView = itemView.findViewById(R.id.tvLaboratory)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)

        fun bind(labResult: LabResult) {
            tvTestName.text = labResult.testName
            tvDate.text = dateFormat.format(labResult.date)

            val resultText = buildString {
                append("Результат: ${labResult.result}")
                if (labResult.unit.isNotBlank()) append(" ${labResult.unit}")
            }
            tvResult.text = resultText

            if (labResult.referenceRange.isNotBlank()) {
                tvReference.text = "Норма: ${labResult.referenceRange}${if (labResult.unit.isNotBlank()) " ${labResult.unit}" else ""}"
                tvReference.visibility = View.VISIBLE
            } else {
                tvReference.visibility = View.GONE
            }

            if (labResult.laboratoryName.isNotBlank()) {
                tvLaboratory.text = "Лаборатория: ${labResult.laboratoryName}"
                tvLaboratory.visibility = View.VISIBLE
            } else {
                tvLaboratory.visibility = View.GONE
            }

            applyStatus(labResult.status)

            if (onDeleteClick != null && labResult.id.isNotBlank()) {
                itemView.setOnLongClickListener {
                    onDeleteClick.invoke(labResult)
                    true
                }
            } else {
                itemView.setOnLongClickListener(null)
            }
        }

        private fun applyStatus(status: String) {
            when (status) {
                "normal" -> {
                    statusIndicator.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#4CAF50"))
                    tvStatus.text = "Норма"
                    tvStatus.setTextColor(Color.parseColor("#2E7D32"))
                    tvStatus.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E8F5E9"))
                }
                "abnormal" -> {
                    statusIndicator.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#F44336"))
                    tvStatus.text = "Отклонение"
                    tvStatus.setTextColor(Color.parseColor("#C62828"))
                    tvStatus.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#FFEBEE"))
                }
                "borderline" -> {
                    statusIndicator.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#FF9800"))
                    tvStatus.text = "Погранично"
                    tvStatus.setTextColor(Color.parseColor("#E65100"))
                    tvStatus.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#FFF3E0"))
                }
                else -> {
                    statusIndicator.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#9E9E9E"))
                    tvStatus.text = "Выполнен"
                    tvStatus.setTextColor(Color.parseColor("#616161"))
                    tvStatus.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#F5F5F5"))
                }
            }
        }
    }

    class LabResultDiffCallback : DiffUtil.ItemCallback<LabResult>() {
        override fun areItemsTheSame(oldItem: LabResult, newItem: LabResult) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: LabResult, newItem: LabResult) =
            oldItem == newItem
    }
}