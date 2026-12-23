package com.kaya.ai

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var kayaText: TextView
    private lateinit var tts: TextToSpeech

    private val requestAudio = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 80, 40, 40)

        kayaText = TextView(this)
        kayaText.text = "KAYA AI Ready!"
        kayaText.textSize = 24f

        val listenButton = Button(this)
        listenButton.text = "KAYA Se Baat Karo"

        val speakButton = Button(this)
        speakButton.text = "Voice Test"

        layout.addView(kayaText)
        layout.addView(listenButton)
        layout.addView(speakButton)

        setContentView(layout)

        NotificationHelper(this).requestPermission()

        listenButton.setOnClickListener {
            checkPermissionAndListen()
        }

        speakButton.setOnClickListener {
            speak("Hello! Main KAYA hoon.")
        }
    }

    private fun checkPermissionAndListen() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                requestAudio
            )
        } else {
            startListening()
        }
    }

    private fun startListening() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            speak("Speech recognition available nahi hai.")
            return
        }

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)

        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        )

        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE,
            "hi-IN"
        )

        intent.putExtra(
            RecognizerIntent.EXTRA_PROMPT,
            "KAYA ko command do"
        )

        try {
            startActivityForResult(intent, 102)
        } catch (e: Exception) {
            speak("Voice system start nahi hua.")
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 102 && resultCode == RESULT_OK) {
            val results = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )

            val command = results?.firstOrNull()

            if (command != null) {
                kayaText.text = "Aapne kaha: $command"
                handleCommand(command)
            }
        }
    }

    private fun handleCommand(command: String) {

        val text = command.lowercase(Locale.getDefault())

        val response = when {

            text.contains("battery") ||
            text.contains("बैटरी") ->
                BatteryHelper(this).getBatteryStatus()

            text.contains("internet") ||
            text.contains("network") ||
            text.contains("इंटरनेट") ->
                NetworkHelper(this).getNetworkStatus()

            text.contains("time") ||
            text.contains("समय") ->
                DateTimeHelper().getCurrentTime()

            text.contains("date") ||
            text.contains("तारीख") ->
                DateTimeHelper().getCurrentDate()

            text.contains("search") ||
            text.contains("google") ||
            text.contains("सर्च") -> {
                val query = command
                    .replace("search", "", ignoreCase = true)
                    .replace("google", "", ignoreCase = true)
                    .replace("सर्च", "")
                    .trim()

                if (query.isNotEmpty()) {
                    WebSearch(this).search(query)
                } else {
                    "Kya search karna hai?"
                }
            }

            else -> {
                val appResponse = CommandHandler(this)
                    .handleCommand(command)

                if (appResponse.contains("Command abhi mujhe nahi aati")) {
                    AIEngine().getResponse(command)
                } else {
                    appResponse
                }
            }
        }

        speak(response)
    }

    private fun speak(message: String) {
        kayaText.text = message

        tts.speak(
            message,
            TextToSpeech.QUEUE_FLUSH,
            null,
            "KAYA_RESPONSE"
        )
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale("hi", "IN")
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode,
            permissions,
            grantResults
        )

        if (requestCode == requestAudio &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            startListening()
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }

        super.onDestroy()
    }
}
