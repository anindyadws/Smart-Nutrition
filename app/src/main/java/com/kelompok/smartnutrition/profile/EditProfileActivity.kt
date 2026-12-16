package com.kelompok.smartnutrition.profile

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.R
import com.kelompok.smartnutrition.auth.SessionManager

class EditProfileActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        sessionManager = SessionManager(this)

        val etName = findViewById<EditText>(R.id.etEditName)
        val etEmail = findViewById<EditText>(R.id.etEditEmail)

        val btnSave = findViewById<Button>(R.id.btnSaveProfile)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        // Menampilkan data lama
        etName.setText(sessionManager.getName())
        etEmail.setText(sessionManager.getEmail())

        // Tombol simpan
        btnSave.setOnClickListener {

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
                etEmail.error = "Format email tidak valid"
                return@setOnClickListener
            }

            sessionManager.updateProfile(name, email)

            Toast.makeText(
                this,
                "Profil berhasil diperbarui",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }

        // Tombol batal
        btnCancel.setOnClickListener {
            finish()
        }
    }
}