@file:Suppress("unused")
package ru.staziss_tech.bot.dsl.telegram

import com.github.kotlintelegrambot.entities.ParseMode

/**
 * DSL marker to prevent scope leakage
 */
@DslMarker
annotation class MessageDslMarker

/**
 * Builder for constructing OutgoingMessage in a declarative way.
 */
@MessageDslMarker
open class TelegramMessageBuilder {
    private var text: String = ""
    private var textParts: List<String>? = null
    protected val buttonRows = mutableListOf<List<TelegramMarkup.InlineButton>>()
    private val documents = mutableListOf<TelegramFile>()
    private var parseMode: ParseMode? = null

    fun text(value: String) {
        text = value
    }

    fun text(block: StringBuilder.() -> Unit) {
        text = buildString(block)
    }

    fun textParts(vararg parts: String) {
        textParts = parts.toList()
        text = parts.firstOrNull() ?: ""
    }

    fun html() {
        parseMode = ParseMode.HTML
    }

    fun markdown() {
        parseMode = ParseMode.MARKDOWN
    }

    open fun buttons(block: TelegramButtonsBuilder.() -> Unit) {
        buttonRows.addAll(TelegramButtonsBuilder().apply(block).build())
    }

    open fun buttonRow(block: TelegramButtonRowBuilder.() -> Unit) {
        buttonRows.add(TelegramButtonRowBuilder().apply(block).build())
    }

    fun documents(vararg files: TelegramFile) {
        documents.addAll(files)
    }

    fun document(file: TelegramFile) {
        documents.add(file)
    }

    open fun build(): OutgoingMessage = OutgoingMessage(
        text = text,
        textParts = textParts,
        replyMarkup = if (buttonRows.isNotEmpty()) TelegramMarkup.inlineKeyboard(buttonRows) else null,
        documents = documents.toList(),
        parseMode = parseMode
    )
}

/**
 * Builder for multiple button rows
 */
@MessageDslMarker
open class TelegramButtonsBuilder {
    protected val rows = mutableListOf<List<TelegramMarkup.InlineButton>>()

    open fun row(block: TelegramButtonRowBuilder.() -> Unit) {
        rows.add(TelegramButtonRowBuilder().apply(block).build())
    }

    open fun build(): List<List<TelegramMarkup.InlineButton>> = rows
}

/**
 * Builder for a single row of buttons.
 */
@MessageDslMarker
open class TelegramButtonRowBuilder {
    protected val buttons = mutableListOf<TelegramMarkup.InlineButton>()

    fun callbackButton(text: String, callbackData: String) {
        buttons.add(TelegramMarkup.InlineButton.callback(text, callbackData))
    }

    fun urlButton(text: String, url: String) {
        buttons.add(TelegramMarkup.InlineButton.url(text, url))
    }

    fun add(button: TelegramMarkup.InlineButton) {
        buttons.add(button)
    }

    open fun build(): List<TelegramMarkup.InlineButton> = buttons
}

typealias ButtonRowBuilder = TelegramButtonRowBuilder
typealias ButtonsBuilder = TelegramButtonsBuilder
