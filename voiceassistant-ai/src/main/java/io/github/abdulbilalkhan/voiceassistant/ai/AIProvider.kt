package io.github.abdulbilalkhan.voiceassistant.ai

/** Provider-neutral contract. Implementations may call a remote service or a local model. */
interface AIProvider {
    suspend fun generateReply(messages: List<ChatMessage>): String
}

data class ChatMessage(val role: Role, val content: String) {
    enum class Role { SYSTEM, USER, ASSISTANT }
}
