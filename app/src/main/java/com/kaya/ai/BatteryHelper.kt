package com.kaya.ai

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager

class BatteryHelper(private val context: Context) {

    fun getBatteryStatus(): String {

        val batteryIntent = context.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        val level = batteryIntent?.getIntExtra(
            BatteryManager.EXTRA_LEVEL,
            -1
        ) ?: -1

        val scale = batteryIntent?.getIntExtra(
            BatteryManager.EXTRA_SCALE,
            -1
        ) ?: -1

        if (level < 0 || scale <= 0) {
            return "Battery status nahi mil saka."
        }

        val percentage = level * 100 / scale

        return "Phone ki battery $percentage percent hai."
    }
}
