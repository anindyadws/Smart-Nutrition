package com.kelompok.smartnutrition.children

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.R

class ChildDetailActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvBirthDate: TextView
    private lateinit var tvGender: TextView
    private lateinit var tvWeight: TextView
    private lateinit var tvHeight: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_child_detail)

        tvName = findViewById(R.id.tvDetailName)
        tvBirthDate = findViewById(R.id.tvDetailBirthDate)
        tvGender = findViewById(R.id.tvDetailGender)
        tvWeight = findViewById(R.id.tvDetailWeight)
        tvHeight = findViewById(R.id.tvDetailHeight)

        displayChildData(intent)

        findViewById<Button>(R.id.btnEditChild).setOnClickListener {

            val editIntent = Intent(this, ChildFormActivity::class.java)

            editIntent.putExtra("is_edit", true)
            editIntent.putExtra("child_name", tvName.text.toString())
            editIntent.putExtra("birth_date", tvBirthDate.text.toString())
            editIntent.putExtra("gender", tvGender.text.toString())
            editIntent.putExtra("weight", tvWeight.text.toString().replace(" kg", ""))
            editIntent.putExtra("height", tvHeight.text.toString().replace(" cm", ""))

            startActivityForResult(editIntent, 100)
        }

        findViewById<Button>(R.id.btnDeleteChild).setOnClickListener {

            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Hapus Data Anak")
                .setMessage("Apakah kamu yakin ingin menghapus data anak ini?")
                .setPositiveButton("Ya, Hapus") { _, _ ->

                    val resultIntent = Intent().apply {
                        putExtra("child_position",
                            intent.getIntExtra("child_position", -1))
                        putExtra("is_deleted", true)
                    }

                    setResult(RESULT_FIRST_USER, resultIntent)
                    finish()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    private fun displayChildData(data: Intent?) {
        tvName.text = data?.getStringExtra("child_name") ?: "-"
        tvBirthDate.text = data?.getStringExtra("birth_date") ?: "-"
        tvGender.text = data?.getStringExtra("gender") ?: "-"

        tvWeight.text = data?.getStringExtra("weight")?.let {
            "$it kg"
        } ?: "-"

        tvHeight.text = data?.getStringExtra("height")?.let {
            "$it cm"
        } ?: "-"
    }

    @Deprecated("Deprecated in Android API")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {

            displayChildData(data)

            val resultIntent = Intent(data).apply {
                putExtra(
                    "child_position",
                    intent.getIntExtra("child_position", -1)
                )
            }

            setResult(RESULT_OK, resultIntent)

            Toast.makeText(
                this,
                "Data berhasil diperbarui",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onBackPressed() {
        setResult(RESULT_OK, Intent().apply {
            putExtra("child_position", intent.getIntExtra("child_position", -1))
            putExtra("child_name", tvName.text.toString())
            putExtra("birth_date", tvBirthDate.text.toString())
            putExtra("gender", tvGender.text.toString())
            putExtra("weight", tvWeight.text.toString().replace(" kg", ""))
            putExtra("height", tvHeight.text.toString().replace(" cm", ""))
        })
        super.onBackPressed()
    }
}