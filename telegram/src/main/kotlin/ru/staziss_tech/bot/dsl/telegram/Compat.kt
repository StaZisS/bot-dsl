@file:Suppress("unused")
package ru.staziss_tech.bot.dsl.telegram

import com.github.kotlintelegrambot.entities.ParseMode

/**
 * Provides type aliases and functions matching the old API.
 */

data class OutgoingMessage(
    val text: String,
    val replyMarkup: TelegramMarkup? = null,
    val documents: List<TelegramFile> = emptyList(),
    val textParts: List<String>? = null,
    val parseMode: ParseMode? = null
)

fun OutgoingMessage.toTelegramMessage(chatId: Long) = OutgoingTelegramMessage(
    chatId = chatId,
    text = text,
    replyMarkup = replyMarkup,
    documents = documents,
    textParts = textParts,
    parseMode = parseMode ?: ParseMode.HTML
)

typealias OutgoingFile = TelegramFile

object ReplyMarkup {
    fun inlineKeyboard(rows: List<List<TelegramMarkup.InlineButton>>) = TelegramMarkup.inlineKeyboard(rows)
    fun inlineKeyboard(vararg rows: List<TelegramMarkup.InlineButton>) = TelegramMarkup.inlineKeyboard(rows.toList())
    fun replyKeyboard(rows: List<List<String>>, resize: Boolean = true, oneTime: Boolean = false) =
        TelegramMarkup.replyKeyboard(rows, resize, oneTime)
    fun remove() = TelegramMarkup.remove()
    fun raw(value: com.github.kotlintelegrambot.entities.ReplyMarkup) = TelegramMarkup.raw(value)

    object InlineButton {
        fun callback(text: String, data: String) = TelegramMarkup.InlineButton.callback(text, data)
        fun url(text: String, url: String) = TelegramMarkup.InlineButton.url(text, url)
    }
}

typealias ReplyMarkupInlineButton = TelegramMarkup.InlineButton
