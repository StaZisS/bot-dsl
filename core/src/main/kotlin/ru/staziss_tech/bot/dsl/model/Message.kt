package ru.staziss_tech.bot.dsl.model

data class Message(
    val content: MessageContent,
    val buttons: ButtonLayout? = null,
    val attachments: List<Attachment> = emptyList()
)

sealed interface MessageContent {
    data class Plain(val text: String) : MessageContent
    data class Rich(val parts: List<TextPart>) : MessageContent
    data class MultiPart(val sections: List<MessageContent>) : MessageContent
}
