package com.kaya.ai

import android.content.Context
import android.content.Intent

class AppLauncher(private val context: Context) {

    fun openApp(appName: String): String {

        val apps = mapOf(
            "youtube" to "com.google.android.youtube",
            "whatsapp" to "com.whatsapp",
            "instagram" to "com.instagram.android",
            "telegram" to "org.telegram.messenger",
            "chrome" to "com.android.chrome",
            "spotify" to "com.spotify.music",
            "flipkart" to "com.flipkart.android"
        )

        val packageName = apps[appName.lowercase()]

        if (packageName == null) {
            return "Ye app list mein nahi hai."
        }

        val intent = context.packageManager
            .getLaunchIntentForPackage(packageName)

        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            return "$appName open kar rahi hoon."
        }

        return "$appName phone mein install nahi hai."
    }
}
