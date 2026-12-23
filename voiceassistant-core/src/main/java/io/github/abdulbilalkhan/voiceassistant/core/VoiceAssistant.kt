package io.github.abdulbilalkhan.voiceassistant.core

import android.content.Context

/**
 * Lightweight SDK facade. STT/TTS engines are supplied by their respective modules,
 * keeping the core independent of a particular recognition or AI vendor.
 */
class VoiceAssistant private constructor(
    context: Context,
    val config: AssistantConfig
) {
    private val appContext = context.applicationContext
    @Volatile private var state: AssistantState = AssistantState.IDLE

    fun getState(): AssistantState = state

    /** Returns the application context for adapters that need Android services. */
    fun applicationContext(): Context = appContext

    fun close() { state = AssistantState.CLOSED }

    class Builder(private val context: Context) {
        private val configBuilder = AssistantConfig.Builder()
        fun setLocale(locale: java.util.Locale) = apply { configBuilder.setLocale(locale) }
        fun enableSTT(enabled: Boolean) = apply { configBuilder.enableSTT(enabled) }
        fun enableTTS(enabled: Boolean) = apply { configBuilder.enableTTS(enabled) }
        fun enableNoiseSuppression(enabled: Boolean) = apply { configBuilder.enableNoiseSuppression(enabled) }
        fun enableEchoCancellation(enabled: Boolean) = apply { configBuilder.enableEchoCancellation(enabled) }
        fun enableAutomaticGainControl(enabled: Boolean) = apply { configBuilder.enableAutomaticGainControl(enabled) }
        fun build() = VoiceAssistant(context, configBuilder.build())
    }
}
