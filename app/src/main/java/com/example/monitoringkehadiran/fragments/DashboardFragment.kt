package com.monitoringkehadiran.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.monitoringkehadiran.R
import com.monitoringkehadiran.database.AppDatabase
import com.monitoringkehadiran.databinding.FragmentDashboardBinding
import com.monitoringkehadiran.utils.Constants
import com.monitoringkehadiran.utils.DateHelper
import com.monitoringkehadiran.utils.SessionManager
import java.util.Locale

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private lateinit var db: AppDatabase
    private lateinit var sessionManager: SessionManager

    private var totalPegawai = 0
    private var totalHadir = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getInstance(requireContext())
        sessionManager = SessionManager(requireContext())

        val today = DateHelper.getTodayDate()
        val namaUser = sessionManager.getUserName()
        val userId = sessionManager.getUserId()

        binding.tvGreeting.text = "Selamat datang, $namaUser 👋"
        binding.tvDate.text = DateHelper.getTodayDisplayDate()

        // Jumlah hadir
        db.attendanceDao()
            .countByStatusAndDateUser(
                userId,
                Constants.STATUS_HADIR,
                today
            )
            .observe(viewLifecycleOwner) { count ->

                totalHadir = count

                binding.tvHadir.text = count.toString()

                updatePercentage()
            }

        // Jumlah izin
        db.attendanceDao()
            .countByStatusAndDateUser(
                userId,
                Constants.STATUS_IZIN,
                today
            )
            .observe(viewLifecycleOwner) { count ->

                binding.tvIzin.text = count.toString()
            }

        // Jumlah sakit
        db.attendanceDao()
            .countByStatusAndDateUser(
                userId,
                Constants.STATUS_SAKIT,
                today
            )
            .observe(viewLifecycleOwner) { count ->

                binding.tvSakit.text = count.toString()
            }

        // Jumlah alfa
        db.attendanceDao()
            .countByStatusAndDateUser(
                userId,
                Constants.STATUS_ALFA,
                today
            )
            .observe(viewLifecycleOwner) { count ->

                binding.tvAlfa.text = count.toString()
            }

        // Total data hari ini
        db.attendanceDao()
            .countByDateUser(
                userId,
                today
            )
            .observe(viewLifecycleOwner) { count ->

                totalPegawai = count

                binding.tvTotalPegawai.text = count.toString()

                updatePercentage()
            }

        // Tombol tambah data
        binding.fabTambah.setOnClickListener {
            findNavController().navigate(R.id.inputFragment)
        }

        // Tombol rekap
        binding.btnLihatSemuaHadir.setOnClickListener {
            findNavController().navigate(R.id.rekapFragment)
        }

        binding.btnLihatSemuaTerlambat.setOnClickListener {
            findNavController().navigate(R.id.rekapFragment)
        }

        binding.btnLihatSemuaTidakHadir.setOnClickListener {
            findNavController().navigate(R.id.rekapFragment)
        }
    }

    private fun updatePercentage() {

        if (totalPegawai > 0) {

            val pct = (totalHadir * 100f / totalPegawai)

            binding.tvPersentase.text =
                String.format(Locale.getDefault(), "%.1f%%", pct)

            binding.tvPersentaseHadir.text =
                String.format(Locale.getDefault(), "%.1f%% Hadir", pct)

        } else {

            binding.tvPersentase.text = "0%"

            binding.tvPersentaseHadir.text = "0% Hadir"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}