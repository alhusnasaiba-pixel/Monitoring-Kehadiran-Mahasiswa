package com.monitoringkehadiran.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.monitoringkehadiran.R
import com.monitoringkehadiran.database.AttendanceEntity
import com.monitoringkehadiran.databinding.ItemAttendanceBinding
import com.monitoringkehadiran.utils.Constants
import com.monitoringkehadiran.utils.DateHelper

class AttendanceAdapter : ListAdapter<AttendanceEntity, AttendanceAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemAttendanceBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AttendanceEntity) {
            binding.tvNama.text = item.namaMahasiswa
            binding.tvNim.text = "NIM ${item.nim}"
            binding.tvMataKuliah.text = item.mataKuliah
            binding.tvTanggal.text = DateHelper.formatDisplayDate(item.tanggal)
            binding.tvWaktu.text = item.waktu
            binding.tvStatus.text = item.status

            // Inisial avatar
            val inisial = item.namaMahasiswa.split(" ")
                .take(2).joinToString("") { it.first().uppercase() }
            binding.tvInisial.text = inisial

            // Warna status
            val (bgColor, textColor) = when (item.status) {
                Constants.STATUS_HADIR -> Pair(R.color.color_hadir, R.color.white)
                Constants.STATUS_IZIN -> Pair(R.color.color_izin, R.color.white)
                Constants.STATUS_SAKIT -> Pair(R.color.color_sakit, R.color.white)
                Constants.STATUS_ALFA -> Pair(R.color.color_alfa, R.color.white)
                else -> Pair(R.color.gray_200, R.color.gray_800)
            }
            binding.tvStatus.backgroundTintList =
                ContextCompat.getColorStateList(binding.root.context, bgColor)
            binding.tvStatus.setTextColor(
                ContextCompat.getColor(binding.root.context, textColor)
            )

            // Warna avatar sesuai status
            val avatarColor = when (item.status) {
                Constants.STATUS_HADIR -> R.color.color_hadir
                Constants.STATUS_IZIN -> R.color.color_izin
                Constants.STATUS_SAKIT -> R.color.color_sakit
                Constants.STATUS_ALFA -> R.color.color_alfa
                else -> R.color.primary
            }
            binding.cvInisial.backgroundTintList =
                ContextCompat.getColorStateList(binding.root.context, avatarColor)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAttendanceBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<AttendanceEntity>() {
        override fun areItemsTheSame(oldItem: AttendanceEntity, newItem: AttendanceEntity) =
            oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: AttendanceEntity, newItem: AttendanceEntity) =
            oldItem == newItem
    }
}