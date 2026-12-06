package com.kelompok.smartnutrition.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.R

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvInitial: TextView
    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvFullName: TextView
    private lateinit var tvFullEmail: TextView

    private var userName = "Nama Pengguna"
    private var userEmail = "email@example.com"

    private val editProfileLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == RESULT_OK) {
                val data = result.data

                userName = data?.getStringExtra("user_name") ?: userName
                userEmail = data?.getStringExtra("user_email") ?: userEmail

                displayProfile()

                Toast.makeText(
                    this,
                    "Profil berhasil diperbarui",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Menghubungkan komponen tampilan
        tvInitial = findViewById(R.id.tvProfileInitial)
        tvName = findViewById(R.id.tvProfileName)
        tvEmail = findViewById(R.id.tvProfileEmail)
        tvFullName = findViewById(R.id.tvFullName)
        tvFullEmail = findViewById(R.id.tvFullEmail)

        // Mengambil data profil
        userName = intent.getStringExtra("user_name") ?: userName
        userEmail = intent.getStringExtra("user_email") ?: userEmail

        displayProfile()

        // Tombol Kembali
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // Tombol Edit Profil
        findViewById<Button>(R.id.btnEditProfile).setOnClickListener {

            val editIntent = Intent(this, EditProfileActivity::class.java).apply {
                putExtra("user_name", userName)
                putExtra("user_email", userEmail)
            }

            editProfileLauncher.launch(editIntent)
        }

        // Tombol Logout
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            Toast.makeText(
                this,
                "Logout akan dihubungkan dengan sistem autentikasi",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Menampilkan data profil
    private fun displayProfile() {
        tvInitial.text = userName.firstOrNull()?.uppercase() ?: "U"
        tvName.text = userName
        tvEmail.text = userEmail
        tvFullName.text = userName
        tvFullEmail.text = userEmail
    }
}