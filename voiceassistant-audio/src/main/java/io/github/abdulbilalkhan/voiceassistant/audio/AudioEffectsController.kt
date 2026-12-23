package io.github.abdulbilalkhan.voiceassistant.audio

import android.media.audiofx.AcousticEchoCanceler
import android.media.audiofx.AutomaticGainControl
import android.media.audiofx.NoiseSuppressor

data class AudioEffectsStatus(
    val echoCancellationAvailable: Boolean,
    val noiseSuppressorAvailable: Boolean,
    val automaticGainControlAvailable: Boolean
)

/**
 * Attaches platform audio effects to an active AudioRecord audio session.
 * Create AudioRecord first and pass its audioSessionId. Effects are hardware/device dependent.
 */
class AudioEffectsController(
    audioSessionId: Int,
    enableAec: Boolean = true,
    enableNs: Boolean = true,
    enableAgc: Boolean = false
) : AutoCloseable {
    private val aec = if (enableAec && AcousticEchoCanceler.isAvailable())
        AcousticEchoCanceler.create(audioSessionId) else null
    private val ns = if (enableNs && NoiseSuppressor.isAvailable())
        NoiseSuppressor.create(audioSessionId) else null
    private val agc = if (enableAgc && AutomaticGainControl.isAvailable())
        AutomaticGainControl.create(audioSessionId) else null

    init {
        aec?.enabled = true
        ns?.enabled = true
        agc?.enabled = true
    }

    fun status() = AudioEffectsStatus(
        AcousticEchoCanceler.isAvailable(),
        NoiseSuppressor.isAvailable(),
        AutomaticGainControl.isAvailable()
    )

    override fun close() {
        aec?.release()
        ns?.release()
        agc?.release()
    }
}
