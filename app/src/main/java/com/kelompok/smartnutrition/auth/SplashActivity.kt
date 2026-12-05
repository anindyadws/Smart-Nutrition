package com.kelompok.smartnutrition.auth

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.dashboard.DashboardActivity
import com.kelompok.smartnutrition.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Animasi muncul perlahan
        binding.splashRoot.alpha = 0f
        binding.splashRoot.animate().alpha(1f).setDuration(800).start()

        val session = SessionManager(this)

        Handler(Looper.getMainLooper()).postDelayed({
            val tujuan = if (session.isLoggedIn()) {
                DashboardActivity::class.java
            } else {
                LoginActivity::class.java
            }
            startActivity(Intent(this, tujuan))
            finish()
        }, 2000)
    }
}