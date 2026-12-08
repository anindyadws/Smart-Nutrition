package com.kelompok.smartnutrition.measurement

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.databinding.ActivityMeasurementFormBinding
import java.util.Calendar

class MeasurementFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMeasurementFormBinding

    // DATA DUMMY: nanti diganti data dari API Children
    private val dummyChildren = listOf(
        Pair("Budi", "Laki-laki"),
        Pair("Ani", "Perempuan")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMeasurementFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinner()
        setupDatePicker()

        binding.btnSave.setOnClickListener {
            if (validateInput()) {
                // Nanti diganti dengan panggilan API
                Toast.makeText(this, "Validasi lolos, data siap dikirim", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupSpinner() {
        val names = dummyChildren.map { it.first }
        binding.spinnerChild.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, names)

        binding.spinnerChild.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                binding.tvGender.text = "Jenis kelamin: ${dummyChildren[pos].second}"
            }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
    }

    private fun setupDatePicker() {
        binding.etDate.setOnClickListener {
            val now = Calendar.getInstance()
            DatePickerDialog(this, { _, y, m, d ->
                binding.etDate.setText(String.format("%04d-%02d-%02d", y, m + 1, d))
                binding.etDate.error = null
            }, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH)).apply {
                datePicker.maxDate = System.currentTimeMillis() // tidak boleh masa depan
            }.show()
        }
    }

    private fun validateInput(): Boolean {
        val age = binding.etAgeMonths.text.toString().trim()
        val weight = binding.etWeight.text.toString().trim()
        val height = binding.etHeight.text.toString().trim()

        if (binding.etDate.text.isNullOrBlank()) {
            binding.etDate.error = "Tanggal wajib diisi"
            return false
        }
        val ageVal = age.toIntOrNull()
        if (ageVal == null || ageVal !in 0..60) {
            binding.etAgeMonths.error = "Umur harus 0-60 bulan"
            return false
        }
        val weightVal = weight.toDoubleOrNull()
        if (weightVal == null || weightVal < 1.0 || weightVal > 40.0) {
            binding.etWeight.error = "Berat harus 1-40 kg"
            return false
        }
        val heightVal = height.toDoubleOrNull()
        if (heightVal == null || heightVal < 40.0 || heightVal > 130.0) {
            binding.etHeight.error = "Tinggi harus 40-130 cm"
            return false
        }
        return true
    }
}