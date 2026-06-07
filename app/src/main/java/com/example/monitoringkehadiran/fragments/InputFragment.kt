package com.monitoringkehadiran.fragments

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.monitoringkehadiran.database.AppDatabase
import com.monitoringkehadiran.databinding.FragmentInputBinding
import com.monitoringkehadiran.utils.Constants
import com.monitoringkehadiran.utils.DateHelper
import kotlinx.coroutines.launch
import java.util.Calendar
import com.monitoringkehadiran.utils.SessionManager
import com.monitoringkehadiran.database.AttendanceEntity

class InputFragment : Fragment() {

    private var _binding: FragmentInputBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase
    private lateinit var sessionManager: SessionManager
    private var selectedDate = DateHelper.getTodayDate()
    private var selectedStatus = Constants.STATUS_HADIR

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getInstance(requireContext())
        sessionManager = SessionManager(requireContext())

        // Setup dropdown mata kuliah
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            Constants.MATA_KULIAH_LIST
        )
        binding.actvMataKuliah.setAdapter(adapter)

        // Tanggal default
        binding.tvTanggal.text = DateHelper.formatDisplayDate(selectedDate)

        // Date picker
        binding.btnPickDate.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    selectedDate = String.format("%04d-%02d-%02d", year, month + 1, day)
                    binding.tvTanggal.text = DateHelper.formatDisplayDate(selectedDate)
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // Status radio
        binding.rgStatus.setOnCheckedChangeListener { _, checkedId ->
            selectedStatus = when (checkedId) {
                binding.rbHadir.id -> Constants.STATUS_HADIR
                binding.rbIzin.id -> Constants.STATUS_IZIN
                binding.rbSakit.id -> Constants.STATUS_SAKIT
                binding.rbAlfa.id -> Constants.STATUS_ALFA
                else -> Constants.STATUS_HADIR
            }
        }

        binding.rbHadir.isChecked = true

        // Simpan
        binding.btnSimpan.setOnClickListener {
            simpanKehadiran()
        }

        // Back
        binding.ivBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun simpanKehadiran() {
        val nama = binding.etNama.text.toString().trim()
        val nim = binding.etNim.text.toString().trim()
        val mataKuliah = binding.actvMataKuliah.text.toString().trim()

        if (nama.isEmpty()) {
            binding.etNama.error = "Nama tidak boleh kosong"
            return
        }
        if (nim.isEmpty()) {
            binding.etNim.error = "NIM tidak boleh kosong"
            return
        }
        if (mataKuliah.isEmpty()) {
            Toast.makeText(
                requireContext(),
                "Pilih mata kuliah terlebih dahulu",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val attendance = AttendanceEntity(
            userId = sessionManager.getUserId(),
            namaMahasiswa = nama,
            nim = nim,
            mataKuliah = mataKuliah,
            tanggal = selectedDate,
            status = selectedStatus,
            waktu = "00:00"
        )

        lifecycleScope.launch {
            db.attendanceDao().insertAttendance(attendance)
            requireActivity().runOnUiThread {
                Toast.makeText(requireContext(), "Kehadiran berhasil disimpan", Toast.LENGTH_SHORT)
                    .show()
                findNavController().popBackStack()
            }
        }
    }
}