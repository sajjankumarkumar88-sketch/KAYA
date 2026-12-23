package com.kaya.ai

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

class NetworkHelper(private val context: Context) {

    fun getNetworkStatus(): String {

        val manager = context.getSystemService(
            Context.CONNECTIVITY_SERVICE
        ) as ConnectivityManager

        val network = manager.activeNetwork

        if (network == null) {
            return "Internet connected nahi hai."
        }

        val capabilities = manager.getNetworkCapabilities(network)

        if (capabilities == null) {
            return "Internet connected nahi hai."
        }

        val connected = capabilities.hasCapability(
            NetworkCapabilities.NET_CAPABILITY_INTERNET
        )

        return if (connected) {
            "Phone ka network available hai."
        } else {
            "Internet connected nahi hai."
        }
    }
}
