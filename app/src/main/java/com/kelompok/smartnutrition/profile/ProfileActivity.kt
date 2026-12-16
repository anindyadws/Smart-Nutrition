package com.kelompok.smartnutrition.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.R
import com.kelompok.smartnutrition.auth.SessionManager
import com.kelompok.smartnutrition.auth.LoginActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        sessionManager = SessionManager(this)

        findViewById<Button>(R.id.btnEditProfile).setOnClickListener {
            startActivity(
                Intent(this, EditProfileActivity::class.java)
            )
        }

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            sessionManager.clearSession()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()

        val name = sessionManager.getName() ?: "Pengguna"
        val email = sessionManager.getEmail() ?: "-"

        findViewById<TextView>(R.id.tvProfileName).text = name
        findViewById<TextView>(R.id.tvProfileEmail).text = email
        findViewById<TextView>(R.id.tvNameInfo).text =
            "Nama Lengkap: $name"
        findViewById<TextView>(R.id.tvEmailInfo).text =
            "Email: $email"
    }
}