package com.kelompok.smartnutrition.history

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.ValueFormatter
import com.kelompok.smartnutrition.databinding.ActivityGrowthHistoryBinding

class GrowthHistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGrowthHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGrowthHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val childId = intent.getIntExtra("child_id", -1)
        val items = HistoryRepository.getHistory(childId)

        binding.rvHistory.layoutManager = LinearLayoutManager(this)
        binding.rvHistory.adapter = HistoryAdapter(items.reversed()) // terbaru di atas

        val labels = items.map { it.date.takeLast(5) }   // "MM-DD"
        showChart(binding.chartWeight, items.map { it.weightKg }, "Berat (kg)", labels)
        showChart(binding.chartHeight, items.map { it.heightCm }, "Tinggi (cm)", labels)
    }

    private fun showChart(chart: LineChart, values: List<Double>, label: String, labels: List<String>) {
        if (values.isEmpty()) {
            chart.clear()
            chart.setNoDataText("Belum ada data pengukuran")
            return
        }
        val entries = values.mapIndexed { i, v -> Entry(i.toFloat(), v.toFloat()) }
        val dataSet = LineDataSet(entries, label).apply {
            lineWidth = 2.5f
            circleRadius = 4f
            setDrawValues(true)
            valueTextSize = 10f
        }
        chart.data = LineData(dataSet)
        chart.description.isEnabled = false
        chart.axisRight.isEnabled = false
        chart.xAxis.apply {
            position = XAxis.XAxisPosition.BOTTOM
            granularity = 1f
            valueFormatter = object : ValueFormatter() {
                override fun getFormattedValue(value: Float): String =
                    labels.getOrNull(value.toInt()) ?: ""
            }
        }
        chart.invalidate()
    }
}