package com.kelompok.smartnutrition.zscore

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.databinding.ActivityZscoreResultBinding
import com.kelompok.smartnutrition.databinding.ItemZscoreCardBinding
import java.util.Locale

class ZScoreResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityZscoreResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityZscoreResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val measurementId = intent.getIntExtra("measurement_id", -1)
        val result = ZScoreRepository.getResult(measurementId)

        binding.tvChildName.text = result.childName
        binding.tvMeasureInfo.text = "Tanggal pengukuran: ${result.measurementDate}"
        bindCard(binding.cardWaz, result.waz)
        bindCard(binding.cardHaz, result.haz)
        bindCard(binding.cardWhz, result.whz)
    }

    private fun bindCard(card: ItemZscoreCardBinding, item: ZScoreItem) {
        card.tvIndicatorTitle.text = item.title
        card.tvZValue.text = String.format(Locale.US, "%.2f", item.zScore)
        card.tvStatus.text = item.status
        card.tvExplain.text = item.explanation

        val color = colorForZScore(item.zScore)
        card.tvZValue.setTextColor(color)
        card.tvStatus.setTextColor(color)
    }

    // Warna hanya penanda visual sederhana. Teks status asli dari backend.
    private fun colorForZScore(z: Double): Int = when {
        z < -3 || z > 3 -> Color.parseColor("#C62828")
        z < -2 || z > 2 -> Color.parseColor("#EF6C00")
        else -> Color.parseColor("#2E7D32")
    }
}