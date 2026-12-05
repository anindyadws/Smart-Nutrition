package com.kelompok.smartnutrition.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.kelompok.smartnutrition.databinding.ItemHistoryBinding
import java.util.Locale

class HistoryAdapter(private val items: List<HistoryItem>) :
    RecyclerView.Adapter<HistoryAdapter.VH>() {

    class VH(val b: ItemHistoryBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.b.tvDate.text = "${item.date} (${item.ageMonths} bulan)"
        holder.b.tvBodyData.text =
            String.format(Locale.US, "BB %.1f kg  |  TB %.1f cm", item.weightKg, item.heightCm)
        holder.b.tvZScores.text = String.format(
            Locale.US, "WAZ %.2f  |  HAZ %.2f  |  WHZ %.2f", item.waz, item.haz, item.whz
        )
    }

    override fun getItemCount() = items.size
}