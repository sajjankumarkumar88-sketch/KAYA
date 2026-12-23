package com.kaya.ai

import android.content.Context
import android.content.Intent
import android.net.Uri

class WebSearch(private val context: Context) {

    fun search(query: String): String {

        return try {

            val url = "https://www.google.com/search?q=" +
                    Uri.encode(query)

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
            )

            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

            context.startActivity(intent)

            "Google par search kar rahi hoon."

        } catch (e: Exception) {

            "Internet search open nahi ho paayi."
        }
    }
}
