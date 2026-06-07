package com.monitoringkehadiran.utils

import java.text.SimpleDateFormat
import java.util.*

object DateHelper {

    fun getTodayDate(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(Date())
    }

    fun getTodayDisplayDate(): String {
        val sdf = SimpleDateFormat("dd MMMM yyyy", Locale("id"))
        return sdf.format(Date())
    }

    fun formatDisplayDate(date: String): String {
        return try {
            val input = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val output = SimpleDateFormat("dd MMMM yyyy", Locale("id"))
            output.format(input.parse(date)!!)
        } catch (e: Exception) {
            date
        }
    }

    fun getCurrentTime(): String {
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }

    fun getCurrentMonthYear(): String {
        val sdf = SimpleDateFormat("yyyy-MM", Locale.getDefault())
        return sdf.format(Date())
    }

    fun getMonthYearDisplay(): String {
        val sdf = SimpleDateFormat("MMMM yyyy", Locale("id"))
        return sdf.format(Date())
    }
}