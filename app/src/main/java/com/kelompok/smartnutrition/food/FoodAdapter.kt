package com.kelompok.smartnutrition.food

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.kelompok.smartnutrition.databinding.ItemFoodBinding
import java.util.Locale

class FoodAdapter(private val items: List<FoodItem>) :
    RecyclerView.Adapter<FoodAdapter.VH>() {

    class VH(val b: ItemFoodBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.b.tvFoodName.text = item.name
        holder.b.tvFoodCategory.text = "${item.category}  •  ${item.servingSize}"

        val kcal = item.calories?.let { String.format(Locale.US, "%.0f kkal", it) } ?: "kalori -"
        val prot = item.protein?.let { String.format(Locale.US, "%.1f g protein", it) } ?: "protein -"
        holder.b.tvNutrition.text = "$kcal  |  $prot"

        holder.b.tvEstimateBadge.visibility = if (item.isEstimate) View.VISIBLE else View.GONE
        holder.b.tvFoodNote.text = item.note
    }

    override fun getItemCount() = items.size
}