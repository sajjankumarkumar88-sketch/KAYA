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
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var kayaText: TextView
    private lateinit var tts: TextToSpeech

    private val requestAudio = 101
    private val requestSpeech = 102

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 80, 40, 40)

        kayaText = TextView(this)
        kayaText.text = "KAYA AI ready hai!"
        kayaText.textSize = 24f

        val listenButton = Button(this)
        listenButton.text = "KAYA se Baat Karo"

        val speakButton = Button(this)
        speakButton.text = "KAYA ki Voice Test"

        layout.addView(kayaText)
        layout.addView(listenButton)
        layout.addView(speakButton)

        setContentView(layout)

        listenButton.setOnClickListener {
            checkPermissionAndListen()
        }

        speakButton.setOnClickListener {
            speak("Hello! Main KAYA hoon. Main aapki assistant hoon.")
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
            kayaText.text = "Speech recognition available nahi hai."
            return
        }

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        )
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN")
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "hi-IN")
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "KAYA ko command do")

        try {
            startActivityForResult(intent, requestSpeech)
        } catch (e: Exception) {
            kayaText.text = "Voice system start nahi hua."
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == requestSpeech && resultCode == RESULT_OK) {
            val results = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )

            val command = results?.firstOrNull()?.lowercase(Locale.getDefault())

            if (command != null) {
                kayaText.text = "Aapne kaha: $command"
                handleCommand(command)
            }
        }
    }

    private fun handleCommand(command: String) {
        when {
            command.contains("hello") || command.contains("हेलो") -> {
                speak("Hello! Main KAYA hoon.")
            }

            command.contains("naam") || command.contains("name") -> {
                speak("Mera naam KAYA hai.")
            }

            command.contains("time") || command.contains("समय") -> {
                val time = java.text.SimpleDateFormat(
                    "hh:mm a",
                    Locale.getDefault()
                ).format(java.util.Date())

                speak("Abhi time hai $time")
            }

            else -> {
                speak("Aapki command sun li hai. Abhi main seekh rahi hoon.")
            }
        }
    }

    private fun speak(message: String) {
        kayaText.text = message
        tts.speak(
            message,
            TextToSpeech.QUEUE_FLUSH,
            null,
            "KAYA_SPEECH"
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
        } else {
            kayaText.text = "Microphone permission deni hogi."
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
