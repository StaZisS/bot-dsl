package ru.staziss_tech.bot.dsl.render

import ru.staziss_tech.bot.dsl.model.Message

interface MessageRenderer<T> {
    fun render(message: Message): T
    val constraints: PlatformConstraints
}

data class PlatformConstraints(
    val maxTextLength: Int,
    val maxCaptionLength: Int,
    val maxButtonsPerRow: Int,
    val maxRows: Int,
    val supportedFormats: Set<TextFormatFeature>
)

enum class TextFormatFeature {
    BOLD, ITALIC, CODE, CODE_BLOCK, LINK, MENTION,
    SPOILER, STRIKETHROUGH, UNDERLINE, QUOTE
}
