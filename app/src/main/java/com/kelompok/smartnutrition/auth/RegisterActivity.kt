package com.kelompok.smartnutrition.auth

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kelompok.smartnutrition.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            if (validasiInput()) {
                prosesRegister()
            }
        }

        // Kembali ke halaman Login
        binding.tvToLogin.setOnClickListener {
            finish()
        }
    }

    private fun validasiInput(): Boolean {
        val nama = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        val konfirmasi = binding.etConfirmPassword.text.toString()
        var valid = true

        binding.tilName.error = null
        binding.tilEmail.error = null
        binding.tilPassword.error = null
        binding.tilConfirmPassword.error = null

        if (nama.isEmpty()) {
            binding.tilName.error = "Nama wajib diisi"
            valid = false
        } else if (nama.length < 3) {
            binding.tilName.error = "Nama minimal 3 karakter"
            valid = false
        }

        if (email.isEmpty()) {
            binding.tilEmail.error = "Email wajib diisi"
            valid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Format email tidak valid"
            valid = false
        }

        if (password.isEmpty()) {
            binding.tilPassword.error = "Password wajib diisi"
            valid = false
        } else if (password.length < 6) {
            binding.tilPassword.error = "Password minimal 6 karakter"
            valid = false
        }

        if (konfirmasi.isEmpty()) {
            binding.tilConfirmPassword.error = "Konfirmasi password wajib diisi"
            valid = false
        } else if (konfirmasi != password) {
            binding.tilConfirmPassword.error = "Password tidak sama"
            valid = false
        }

        return valid
    }

    private fun prosesRegister() {
        // TODO: sambungkan ke API register setelah format backend jelas
        Toast.makeText(
            this,
            "Validasi berhasil. API register belum disambungkan",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun tampilkanLoading(loading: Boolean) {
        binding.progressRegister.visibility = if (loading) View.VISIBLE else View.GONE
        binding.btnRegister.isEnabled = !loading
    }
}