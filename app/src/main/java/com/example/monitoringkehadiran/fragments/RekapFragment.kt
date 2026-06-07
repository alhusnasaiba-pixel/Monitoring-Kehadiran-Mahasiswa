package com.monitoringkehadiran.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.monitoringkehadiran.adapter.AttendanceAdapter
import com.monitoringkehadiran.database.AppDatabase
import com.monitoringkehadiran.databinding.FragmentRekapBinding
import com.monitoringkehadiran.utils.Constants

class RekapFragment : Fragment() {

    // Hapus inner data class Attendance di sini — sudah ada di database/AttendanceEntity.kt

    private var _binding: FragmentRekapBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase
    private lateinit var adapter: AttendanceAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRekapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getInstance(requireContext())
        adapter = AttendanceAdapter()

        binding.rvKehadiran.layoutManager = LinearLayoutManager(requireContext())
        binding.rvKehadiran.adapter = adapter

        db.attendanceDao().getAllAttendance().observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            binding.tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }

        db.attendanceDao().countByStatus(Constants.STATUS_HADIR).observe(viewLifecycleOwner) {
            binding.tvTotalHadir.text = it.toString()
        }
        db.attendanceDao().countByStatus(Constants.STATUS_IZIN).observe(viewLifecycleOwner) {
            binding.tvTotalIzin.text = it.toString()
        }
        db.attendanceDao().countByStatus(Constants.STATUS_SAKIT).observe(viewLifecycleOwner) {
            binding.tvTotalSakit.text = it.toString()
        }
        db.attendanceDao().countByStatus(Constants.STATUS_ALFA).observe(viewLifecycleOwner) {
            binding.tvTotalAlfa.text = it.toString()
        }

        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim()
                if (query.isEmpty()) {
                    db.attendanceDao().getAllAttendance().observe(viewLifecycleOwner) { list ->
                        adapter.submitList(list)
                    }
                } else {
                    db.attendanceDao().searchAttendance(query).observe(viewLifecycleOwner) { list ->
                        adapter.submitList(list)
                    }
                }
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}