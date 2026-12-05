package com.kelompok.smartnutrition.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.R

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etName = findViewById<EditText>(R.id.etEditName)
        val etEmail = findViewById<EditText>(R.id.etEditEmail)
        val btnUpdate = findViewById<Button>(R.id.btnUpdateProfile)

        etName.setText(intent.getStringExtra("user_name") ?: "")
        etEmail.setText(intent.getStringExtra("user_email") ?: "")

        btnUpdate.setOnClickListener {

            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()

            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(
                    this,
                    "Nama dan email wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(
                    this,
                    "Format email tidak valid",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val result = Intent().apply {
                putExtra("user_name", name)
                putExtra("user_email", email)
            }

            setResult(RESULT_OK, result)

            Toast.makeText(
                this,
                "Perubahan profil berhasil",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}