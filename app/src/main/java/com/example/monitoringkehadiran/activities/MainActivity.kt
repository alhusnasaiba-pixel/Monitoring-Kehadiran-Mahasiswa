package com.monitoringkehadiran.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.monitoringkehadiran.R
import com.monitoringkehadiran.databinding.ActivityMainBinding
import com.monitoringkehadiran.utils.SessionManager
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onDestroy() {
        SessionManager(this).logout()
        super.onDestroy()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        binding.bottomNav.setupWithNavController(navController)
    }
}