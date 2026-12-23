package com.kaya.ai

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DateTimeHelper {

    fun getCurrentTime(): String {
        val format = SimpleDateFormat(
            "hh:mm a",
            Locale.getDefault()
        )

        return "Abhi time hai ${format.format(Date())}"
    }

    fun getCurrentDate(): String {
        val format = SimpleDateFormat(
            "dd MMMM yyyy",
            Locale.getDefault()
        )

        return "Aaj ki date hai ${format.format(Date())}"
    }
}
