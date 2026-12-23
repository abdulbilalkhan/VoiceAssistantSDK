package io.github.abdulbilalkhan.voiceassistant.core

import java.util.Locale

/** Immutable configuration shared by VoiceAssistant integrations. */
data class AssistantConfig(
    val locale: Locale = Locale("en", "IN"),
    val enableSpeechRecognition: Boolean = true,
    val enableTextToSpeech: Boolean = true,
    val enableNoiseSuppression: Boolean = true,
    val enableEchoCancellation: Boolean = true,
    val enableAutomaticGainControl: Boolean = false
) {
    class Builder {
        private var locale: Locale = Locale("en", "IN")
        private var stt = true
        private var tts = true
        private var noiseSuppression = true
        private var echoCancellation = true
        private var agc = false

        fun setLocale(value: Locale) = apply { locale = value }
        fun enableSTT(value: Boolean) = apply { stt = value }
        fun enableTTS(value: Boolean) = apply { tts = value }
        fun enableNoiseSuppression(value: Boolean) = apply { noiseSuppression = value }
        fun enableEchoCancellation(value: Boolean) = apply { echoCancellation = value }
        fun enableAutomaticGainControl(value: Boolean) = apply { agc = value }
        fun build() = AssistantConfig(locale, stt, tts, noiseSuppression, echoCancellation, agc)
    }
}
