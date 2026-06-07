package com.monitoringkehadiran.fragments

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.formatter.PercentFormatter
import com.monitoringkehadiran.database.AppDatabase
import com.monitoringkehadiran.databinding.FragmentStatistikBinding
import com.monitoringkehadiran.utils.Constants

class StatistikFragment : Fragment() {

    private var _binding: FragmentStatistikBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase

    private var totalHadir = 0
    private var totalIzin = 0
    private var totalSakit = 0
    private var totalAlfa = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatistikBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        db = AppDatabase.getInstance(requireContext())

        setupChart()

        db.attendanceDao().countByStatus(Constants.STATUS_HADIR).observe(viewLifecycleOwner) {
            totalHadir = it
            binding.tvHadirCount.text = "Hadir : $it"
            updateChart()
        }
        db.attendanceDao().countByStatus(Constants.STATUS_IZIN).observe(viewLifecycleOwner) {
            totalIzin = it
            binding.tvIzinCount.text = "Izin : $it"
            updateChart()
        }
        db.attendanceDao().countByStatus(Constants.STATUS_SAKIT).observe(viewLifecycleOwner) {
            totalSakit = it
            binding.tvSakitCount.text = "Sakit : $it"
            updateChart()
        }
        db.attendanceDao().countByStatus(Constants.STATUS_ALFA).observe(viewLifecycleOwner) {
            totalAlfa = it
            binding.tvAlfaCount.text = "Alfa : $it"
            updateChart()
        }
    }

    private fun setupChart() {
        binding.pieChart.apply {
            setUsePercentValues(true)
            description.isEnabled = false
            isDrawHoleEnabled = true
            holeRadius = 45f
            setHoleColor(Color.WHITE)
            legend.isEnabled = false
            setEntryLabelColor(Color.WHITE)
            setEntryLabelTextSize(12f)
        }
    }

    private fun updateChart() {
        val total = totalHadir + totalIzin + totalSakit + totalAlfa
        binding.tvTotalPertemuan.text = "Total Pertemuan : $total"

        if (total == 0) return

        val entries = listOf(
            PieEntry(totalHadir.toFloat(), "Hadir"),
            PieEntry(totalIzin.toFloat(), "Izin"),
            PieEntry(totalSakit.toFloat(), "Sakit"),
            PieEntry(totalAlfa.toFloat(), "Alfa")
        )

        val dataSet = PieDataSet(entries, "").apply {
            colors = listOf(
                Color.parseColor("#10B981"),
                Color.parseColor("#F59E0B"),
                Color.parseColor("#3B82F6"),
                Color.parseColor("#EF4444")
            )
            valueFormatter = PercentFormatter(binding.pieChart)
            valueTextSize = 13f
            valueTextColor = Color.WHITE
        }

        binding.pieChart.data = PieData(dataSet)
        binding.pieChart.invalidate()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}