package com.monitoringkehadiran.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.monitoringkehadiran.database.AppDatabase
import com.monitoringkehadiran.databinding.ActivityLoginBinding
import com.monitoringkehadiran.utils.SessionManager
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        val db = AppDatabase.getInstance(this)

        binding.btnLogin.setOnClickListener {

            val nim = binding.etNim.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (nim.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "NIM dan Password wajib diisi!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {

                val user = db.userDao().login(nim, password)

                if (user != null) {

                    sessionManager.saveSession(
                        user.id,
                        user.nim,
                        user.namaLengkap,
                        user.email
                    )

                    runOnUiThread {
                        startActivity(
                            Intent(this@LoginActivity, MainActivity::class.java)
                        )
                        finishAffinity()
                    }

                } else {

                    runOnUiThread {
                        Toast.makeText(
                            this@LoginActivity,
                            "NIM atau Password salah!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                }
            }
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        binding.ivBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }
}