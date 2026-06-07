package com.monitoringkehadiran.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.monitoringkehadiran.database.AppDatabase
import com.monitoringkehadiran.database.UserEntity
import com.monitoringkehadiran.databinding.ActivityRegisterBinding
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = AppDatabase.getInstance(this)

        binding.btnRegister.setOnClickListener {
            val nim = binding.etNim.text.toString().trim()
            val nama = binding.etNama.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val konfirmPassword = binding.etKonfirmPassword.text.toString().trim()

            when {
                nim.isEmpty() || nama.isEmpty() || email.isEmpty()
                        || password.isEmpty() || konfirmPassword.isEmpty() -> {
                    Toast.makeText(this, "Semua field wajib diisi!", Toast.LENGTH_SHORT).show()
                }
                password != konfirmPassword -> {
                    Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
                }
                password.length < 6 -> {
                    Toast.makeText(this, "Password minimal 6 karakter!", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    lifecycleScope.launch {
                        val existingUser = db.userDao().getUserByNim(nim)
                        if (existingUser != null) {
                            runOnUiThread {
                                Toast.makeText(this@RegisterActivity, "NIM sudah terdaftar!", Toast.LENGTH_SHORT).show()
                            }
                        } else {
                            db.userDao().insertUser(
                                UserEntity(nim = nim, namaLengkap = nama, email = email, password = password)
                            )
                            runOnUiThread {
                                Toast.makeText(this@RegisterActivity, "Registrasi berhasil! Silakan login.", Toast.LENGTH_SHORT).show()
                                startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                                finish()
                            }
                        }
                    }
                }
            }
        }

        binding.tvLogin.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }
}