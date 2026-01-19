package ru.staziss_tech.bot.dsl.telegram

import com.github.kotlintelegrambot.entities.ParseMode

data class TelegramMessage(
    val text: String,
    val textParts: List<String>? = null,
    val replyMarkup: TelegramMarkup? = null,
    val documents: List<TelegramFile> = emptyList(),
    val parseMode: ParseMode = ParseMode.HTML
)

data class OutgoingTelegramMessage(
    val chatId: Long,
    val text: String,
    val textParts: List<String>? = null,
    val replyMarkup: TelegramMarkup? = null,
    val documents: List<TelegramFile> = emptyList(),
    val parseMode: ParseMode = ParseMode.HTML
)

fun TelegramMessage.withChatId(chatId: Long) = OutgoingTelegramMessage(
    chatId, text, textParts, replyMarkup, documents, parseMode
)
