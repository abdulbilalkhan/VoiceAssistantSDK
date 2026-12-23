package io.github.abdulbilalkhan.voiceassistant.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale
import java.util.UUID

interface TtsListener {
    fun onStarted(utteranceId: String) {}
    fun onCompleted(utteranceId: String) {}
    fun onError(utteranceId: String) {}
}

/** Android TTS adapter. Voice quality depends on installed/downloaded system voices. */
class AndroidTextToSpeech(
    context: Context,
    private val locale: Locale = Locale.getDefault(),
    private val listener: TtsListener? = null,
    private val onInitialized: (Boolean) -> Unit = {}
) {
    private var engine: TextToSpeech? = null
    @Volatile private var ready = false

    init {
        engine = TextToSpeech(context.applicationContext) { status ->
            ready = status == TextToSpeech.SUCCESS
            if (ready) engine?.language = locale
            engine?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(id: String) { listener?.onStarted(id) }
                override fun onDone(id: String) { listener?.onCompleted(id) }
                @Deprecated("Deprecated by Android")
                override fun onError(id: String) { listener?.onError(id) }
                override fun onError(id: String, errorCode: Int) { listener?.onError(id) }
            })
            onInitialized(ready)
        }
    }

    fun isReady(): Boolean = ready
    fun speak(text: String, flush: Boolean = false): String? {
        if (!ready || text.isBlank()) return null
        val id = UUID.randomUUID().toString()
        val mode = if (flush) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
        val result = engine?.speak(text, mode, null, id)
        return if (result == TextToSpeech.SUCCESS) id else null
    }
    fun stop() { engine?.stop() }
    fun setSpeechRate(rate: Float) { if (ready && rate > 0f) engine?.setSpeechRate(rate) }
    fun setPitch(pitch: Float) { if (ready && pitch > 0f) engine?.setPitch(pitch) }
    fun shutdown() { engine?.stop(); engine?.shutdown(); engine = null; ready = false }
}
