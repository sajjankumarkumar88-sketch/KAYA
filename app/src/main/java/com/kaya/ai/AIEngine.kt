package com.kaya.ai

class AIEngine {

    fun getResponse(message: String): String {

        val text = message.lowercase()

        return when {

            text.contains("hello") ||
            text.contains("hi") ||
            text.contains("sat sri akal") ||
            text.contains("namaste") ->
                "Hello! Main KAYA hoon. Batao kya karna hai?"

            text.contains("your name") ||
            text.contains("tumhara naam") ->
                "Mera naam KAYA hai."

            text.contains("who are you") ||
            text.contains("kaun ho") ->
                "Main KAYA AI assistant hoon."

            text.contains("how are you") ||
            text.contains("kaisi ho") ->
                "Main bilkul ready hoon. Tum batao?"

            text.contains("time") ||
            text.contains("samay") ->
                "Time check karne ke liye phone ki clock dekho."

            text.contains("thank") ||
            text.contains("shukriya") ->
                "You're welcome!"

            else ->
                "Main tumhari baat samajhne ki koshish kar rahi hoon. Mera online AI brain abhi connect nahi hua."
        }
    }
}
