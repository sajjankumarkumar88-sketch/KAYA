package com.kaya.ai

class SmartCommand(
    private val appLauncher: AppLauncher
) {

    fun process(command: String): String {

        val text = command.lowercase()

        return when {

            text.contains("youtube") ->
                appLauncher.openApp("youtube")

            text.contains("whatsapp") ->
                appLauncher.openApp("whatsapp")

            text.contains("instagram") ->
                appLauncher.openApp("instagram")

            text.contains("telegram") ->
                appLauncher.openApp("telegram")

            text.contains("spotify") ->
                appLauncher.openApp("spotify")

            text.contains("flipkart") ->
                appLauncher.openApp("flipkart")

            text.contains("chrome") ->
                appLauncher.openApp("chrome")

            text.contains("hello") ||
            text.contains("hi kaya") ->
                "Hello! Main KAYA hoon."

            text.contains("your name") ||
            text.contains("tumhara naam") ->
                "Mera naam KAYA hai."

            else ->
                "Command samajh nahi aayi."
        }
    }
}
