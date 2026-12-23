package com.kaya.ai

import android.content.Context
import android.content.Intent
import android.net.Uri

class CommandHandler(private val context: Context) {

    fun handleCommand(command: String): String {

        val text = command.lowercase()

        when {

            text.contains("youtube") -> {
                openApp("com.google.android.youtube")
                return "YouTube khol rahi hoon."
            }

            text.contains("instagram") -> {
                openApp("com.instagram.android")
                return "Instagram khol rahi hoon."
            }

            text.contains("whatsapp") -> {
                openApp("com.whatsapp")
                return "WhatsApp khol rahi hoon."
            }

            text.contains("telegram") -> {
                openApp("org.telegram.messenger")
                return "Telegram khol rahi hoon."
            }

            text.contains("chrome") -> {
                openApp("com.android.chrome")
                return "Chrome khol rahi hoon."
            }

            text.contains("camera") -> {
                val intent = Intent("android.media.action.IMAGE_CAPTURE")
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
                return "Camera khol rahi hoon."
            }

            text.contains("settings") -> {
                val intent = Intent(
                    android.provider.Settings.ACTION_SETTINGS
                )
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
                return "Settings khol rahi hoon."
            }

            else -> {
                return "Command abhi mujhe nahi aati."
            }
        }
    }

    private fun openApp(packageName: String) {

        val intent = context.packageManager
            .getLaunchIntentForPackage(packageName)

        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    }
}
