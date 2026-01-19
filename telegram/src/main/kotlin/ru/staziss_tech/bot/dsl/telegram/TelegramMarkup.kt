package ru.staziss_tech.bot.dsl.telegram

import com.github.kotlintelegrambot.entities.InlineKeyboardMarkup
import com.github.kotlintelegrambot.entities.KeyboardReplyMarkup
import com.github.kotlintelegrambot.entities.ReplyKeyboardRemove
import com.github.kotlintelegrambot.entities.ReplyMarkup
import com.github.kotlintelegrambot.entities.keyboard.InlineKeyboardButton
import com.github.kotlintelegrambot.entities.keyboard.KeyboardButton

sealed interface TelegramMarkup {
    fun toNative(): ReplyMarkup

    data class InlineKeyboard(val rows: List<List<InlineButton>>) : TelegramMarkup {
        override fun toNative(): ReplyMarkup =
            InlineKeyboardMarkup.create(*rows.map { row -> row.map { it.toNative() } }.toTypedArray())
    }

    data class ReplyKeyboard(
        val rows: List<List<String>>,
        val resize: Boolean = true,
        val oneTime: Boolean = false
    ) : TelegramMarkup {
        override fun toNative(): ReplyMarkup = KeyboardReplyMarkup(
            keyboard = rows.map { row -> row.map(::KeyboardButton) },
            resizeKeyboard = resize,
            oneTimeKeyboard = oneTime
        )
    }

    data object Remove : TelegramMarkup {
        override fun toNative(): ReplyMarkup = ReplyKeyboardRemove(removeKeyboard = true)
    }

    data class Raw(val value: ReplyMarkup) : TelegramMarkup {
        override fun toNative(): ReplyMarkup = value
    }

    data class InlineButton(
        val text: String,
        val callbackData: String? = null,
        val url: String? = null
    ) {
        init {
            require(callbackData != null || url != null) { "Button requires callbackData or url" }
        }

        fun toNative(): InlineKeyboardButton =
            callbackData?.let { InlineKeyboardButton.CallbackData(text, it) }
                ?: InlineKeyboardButton.Url(text, url!!)

        companion object {
            fun callback(text: String, data: String) = InlineButton(text, callbackData = data)
            fun url(text: String, url: String) = InlineButton(text, url = url)
        }
    }

    companion object {
        fun inlineKeyboard(rows: List<List<InlineButton>>) = InlineKeyboard(rows)
        fun replyKeyboard(rows: List<List<String>>, resize: Boolean = true, oneTime: Boolean = false) =
            ReplyKeyboard(rows, resize, oneTime)
        fun remove() = Remove
        fun raw(value: ReplyMarkup) = Raw(value)
    }
}
