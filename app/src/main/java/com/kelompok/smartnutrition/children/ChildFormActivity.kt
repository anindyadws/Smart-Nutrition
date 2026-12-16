package com.kelompok.smartnutrition.children

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.R

class ChildFormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_child_form)

        val etName = findViewById<EditText>(R.id.etChildName)
        val etBirthDate = findViewById<EditText>(R.id.etBirthDate)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val rbMale = findViewById<RadioButton>(R.id.rbMale)
        val rbFemale = findViewById<RadioButton>(R.id.rbFemale)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val btnSave = findViewById<Button>(R.id.btnSaveChild)

        val isEdit = intent.getBooleanExtra("is_edit", false)

        // Mengisi formulir dengan data sebelumnya jika mode edit
        if (isEdit) {
            etName.setText(intent.getStringExtra("child_name"))
            etBirthDate.setText(intent.getStringExtra("birth_date"))
            etWeight.setText(intent.getStringExtra("weight"))
            etHeight.setText(intent.getStringExtra("height"))

            when (intent.getStringExtra("gender")) {
                "Laki-laki" -> rbMale.isChecked = true
                "Perempuan" -> rbFemale.isChecked = true
            }

            btnSave.text = "Perbarui Data Anak"
        }

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val birthDate = etBirthDate.text.toString().trim()
            val genderId = rgGender.checkedRadioButtonId
            val weight = etWeight.text.toString().trim()
            val height = etHeight.text.toString().trim()

            if (name.isEmpty() || birthDate.isEmpty() ||
                genderId == -1 || weight.isEmpty() || height.isEmpty()
            ) {
                Toast.makeText(
                    this,
                    "Semua data harus diisi",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val gender = if (genderId == R.id.rbMale) {
                "Laki-laki"
            } else {
                "Perempuan"
            }

            val resultIntent = intent.apply {
                putExtra("child_name", name)
                putExtra("birth_date", birthDate)
                putExtra("gender", gender)
                putExtra("weight", weight)
                putExtra("height", height)
            }

            setResult(RESULT_OK, resultIntent)

            Toast.makeText(
                this,
                if (isEdit) "Data berhasil diperbarui" else "Data berhasil divalidasi",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}