@file:Suppress("unused")
package ru.staziss_tech.bot.dsl.telegram

import ru.staziss_tech.bot.dsl.builder.message as coreMessage

typealias Message = ru.staziss_tech.bot.dsl.model.Message
typealias MessageContent = ru.staziss_tech.bot.dsl.model.MessageContent
typealias TextPart = ru.staziss_tech.bot.dsl.model.TextPart
typealias Button = ru.staziss_tech.bot.dsl.model.Button
typealias ButtonStyle = ru.staziss_tech.bot.dsl.model.ButtonStyle
typealias ButtonLayout = ru.staziss_tech.bot.dsl.model.ButtonLayout
typealias ButtonRow = ru.staziss_tech.bot.dsl.model.ButtonRow
typealias LayoutType = ru.staziss_tech.bot.dsl.model.LayoutType
typealias Attachment = ru.staziss_tech.bot.dsl.model.Attachment
typealias AttachmentSource = ru.staziss_tech.bot.dsl.model.AttachmentSource

typealias MessageBuilder = ru.staziss_tech.bot.dsl.builder.MessageBuilder
typealias TextBuilder = ru.staziss_tech.bot.dsl.builder.TextBuilder
typealias ButtonLayoutBuilder = ru.staziss_tech.bot.dsl.builder.ButtonLayoutBuilder
// Note: ButtonRowBuilder is defined in MessageDslCompat.kt as TelegramButtonRowBuilder
typealias CoreButtonRowBuilder = ru.staziss_tech.bot.dsl.builder.ButtonRowBuilder

// Entry point
fun message(block: MessageBuilder.() -> Unit): Message = coreMessage(block)
