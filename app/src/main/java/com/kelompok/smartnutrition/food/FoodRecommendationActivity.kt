package com.kelompok.smartnutrition.food

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.kelompok.smartnutrition.databinding.ActivityFoodRecommendationBinding

class FoodRecommendationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodRecommendationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFoodRecommendationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Status gizi dikirim dari layar Z-Score (nanti). Kosong = rekomendasi umum.
        val status = intent.getStringExtra("status") ?: ""
        if (status.isNotEmpty()) {
            binding.tvFoodIntro.text = "Sesuai status gizi: $status"
        }

        val foods = FoodRepository.getRecommendations(status)
        binding.rvFood.layoutManager = LinearLayoutManager(this)
        binding.rvFood.adapter = FoodAdapter(foods)
    }
}