package ru.staziss_tech.bot.dsl.telegram

import com.github.kotlintelegrambot.Bot
import com.github.kotlintelegrambot.entities.ChatId
import com.github.kotlintelegrambot.entities.inputmedia.InputMediaDocument
import com.github.kotlintelegrambot.entities.inputmedia.MediaGroup

private const val TEXT_LIMIT = 4096
private const val CAPTION_LIMIT = 1024

fun Bot.send(message: OutgoingTelegramMessage) {
    val parts = expandTextParts(message)

    when {
        message.documents.size == 1 -> sendWithSingleDocument(message, parts)
        message.documents.size > 1 -> sendWithMediaGroup(message, parts)
        parts.size <= 1 -> sendSingleMessage(message, parts.firstOrNull() ?: message.text)
        else -> sendMultipleMessages(message, parts)
    }
}

private fun Bot.sendWithSingleDocument(message: OutgoingTelegramMessage, parts: List<String>) {
    val canUseCaption = parts.size <= 1 && (parts.firstOrNull()?.length ?: 0) <= CAPTION_LIMIT

    if (canUseCaption) {
        sendDocument(
            chatId = ChatId.fromId(message.chatId),
            document = message.documents.first().native,
            caption = parts.firstOrNull()?.takeIf { it.isNotBlank() },
            replyMarkup = message.replyMarkup?.toNative(),
            parseMode = message.parseMode
        )
    } else {
        parts.forEach { part ->
            sendMessage(ChatId.fromId(message.chatId), part.ifBlank { " " }, parseMode = message.parseMode)
        }
        sendDocument(
            chatId = ChatId.fromId(message.chatId),
            document = message.documents.first().native,
            replyMarkup = message.replyMarkup?.toNative(),
            parseMode = message.parseMode
        )
    }
}

private fun Bot.sendWithMediaGroup(message: OutgoingTelegramMessage, parts: List<String>) {
    require(message.documents.size <= 10) { "Telegram media group supports up to 10 items" }

    val text = parts.joinToString("\n\n").ifBlank { " " }
    sendMessage(
        chatId = ChatId.fromId(message.chatId),
        text = text,
        replyMarkup = message.replyMarkup?.toNative(),
        parseMode = message.parseMode
    )

    val media = message.documents.map { InputMediaDocument(media = it.native) }
    sendMediaGroup(ChatId.fromId(message.chatId), MediaGroup.from(*media.toTypedArray()))
}

private fun Bot.sendSingleMessage(message: OutgoingTelegramMessage, text: String) {
    sendMessage(
        chatId = ChatId.fromId(message.chatId),
        text = text.ifBlank { " " },
        replyMarkup = message.replyMarkup?.toNative(),
        parseMode = message.parseMode
    )
}

private fun Bot.sendMultipleMessages(message: OutgoingTelegramMessage, parts: List<String>) {
    parts.dropLast(1).forEach { part ->
        sendMessage(ChatId.fromId(message.chatId), part.ifBlank { " " }, parseMode = message.parseMode)
    }
    sendSingleMessage(message, parts.last())
}

private fun expandTextParts(message: OutgoingTelegramMessage): List<String> {
    val baseParts = message.textParts?.takeIf { it.isNotEmpty() } ?: listOf(message.text)
    return baseParts.flatMap { splitText(it, TEXT_LIMIT) }.filter { it.isNotEmpty() }
}

private fun splitText(text: String, limit: Int): List<String> {
    if (text.length <= limit) return listOf(text)

    val parts = mutableListOf<String>()
    var start = 0

    while (start < text.length) {
        if (text.length - start <= limit) {
            parts += text.substring(start)
            break
        }

        val window = text.substring(start, start + limit)
        val splitOffset = findSplitPoint(window)
        parts += text.substring(start, start + splitOffset)
        start += splitOffset
    }

    return parts.filter { it.isNotEmpty() }
}

private fun findSplitPoint(window: String): Int {
    window.lastIndexOf("\n\n").takeIf { it > 0 }?.let { return it + 2 }
    window.lastIndexOf('\n').takeIf { it > 0 }?.let { return it + 1 }
    window.lastIndexOf(' ').takeIf { it > 0 }?.let { return it + 1 }
    return window.length
}
