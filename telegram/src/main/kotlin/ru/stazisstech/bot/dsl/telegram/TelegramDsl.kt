@file:Suppress("unused")
package ru.stazisstech.bot.dsl.telegram

import ru.stazisstech.bot.dsl.builder.message as coreMessage

typealias Message = ru.stazisstech.bot.dsl.model.Message
typealias MessageContent = ru.stazisstech.bot.dsl.model.MessageContent
typealias TextPart = ru.stazisstech.bot.dsl.model.TextPart
typealias Button = ru.stazisstech.bot.dsl.model.Button
typealias ButtonStyle = ru.stazisstech.bot.dsl.model.ButtonStyle
typealias ButtonLayout = ru.stazisstech.bot.dsl.model.ButtonLayout
typealias ButtonRow = ru.stazisstech.bot.dsl.model.ButtonRow
typealias LayoutType = ru.stazisstech.bot.dsl.model.LayoutType
typealias Attachment = ru.stazisstech.bot.dsl.model.Attachment
typealias AttachmentSource = ru.stazisstech.bot.dsl.model.AttachmentSource

typealias MessageBuilder = ru.stazisstech.bot.dsl.builder.MessageBuilder
typealias TextBuilder = ru.stazisstech.bot.dsl.builder.TextBuilder
typealias ButtonLayoutBuilder = ru.stazisstech.bot.dsl.builder.ButtonLayoutBuilder
// Note: ButtonRowBuilder is defined in MessageDslCompat.kt as TelegramButtonRowBuilder
typealias CoreButtonRowBuilder = ru.stazisstech.bot.dsl.builder.ButtonRowBuilder

// Entry point
fun message(block: MessageBuilder.() -> Unit): Message = coreMessage(block)
