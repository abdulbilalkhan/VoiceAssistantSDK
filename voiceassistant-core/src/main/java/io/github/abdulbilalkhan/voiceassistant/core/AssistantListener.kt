package io.github.abdulbilalkhan.voiceassistant.core

/** Receives assistant lifecycle and text events. */
interface AssistantListener {
    fun onStateChanged(state: AssistantState) {}
    fun onTranscript(text: String, isFinal: Boolean) {}
    fun onError(error: Throwable) {}
}

enum class AssistantState { IDLE, LISTENING, SPEAKING, CLOSED }
