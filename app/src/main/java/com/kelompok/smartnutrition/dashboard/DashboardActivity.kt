package com.kelompok.smartnutrition.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.R
import com.kelompok.smartnutrition.children.ChildListActivity
import com.kelompok.smartnutrition.profile.ProfileActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Tombol Kelola Data Anak
        val btnChildren = findViewById<Button>(R.id.btnChildren)

        btnChildren.setOnClickListener {
            val intent = Intent(this, ChildListActivity::class.java)
            startActivity(intent)
        }

        // Tombol Profil Saya
        val btnProfile = findViewById<Button>(R.id.btnProfile)

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}