package com.monitoringkehadiran.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.monitoringkehadiran.activities.WelcomeActivity
import com.monitoringkehadiran.databinding.FragmentProfileBinding
import com.monitoringkehadiran.utils.SessionManager

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())

        // Tampilkan data user
        binding.tvNama.text = sessionManager.getUserName()
        binding.tvNim.text = sessionManager.getUserNim()
        binding.tvEmail.text = sessionManager.getUserEmail()

        // Inisial avatar
        val nama = sessionManager.getUserName()
        val inisial = if (nama.isNotEmpty()) {
            nama.split(" ").take(2).joinToString("") { it.first().uppercase() }
        } else "?"
        binding.tvInisial.text = inisial

        // Logout
        binding.btnLogout.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Logout")
                .setMessage("Apakah Anda yakin ingin keluar?")
                .setPositiveButton("Ya") { _, _ ->
                    sessionManager.logout()
                    startActivity(Intent(requireContext(), WelcomeActivity::class.java))
                    requireActivity().finishAffinity()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}