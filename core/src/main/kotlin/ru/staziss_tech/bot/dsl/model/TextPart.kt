package ru.staziss_tech.bot.dsl.model

sealed interface TextPart {
    data class Text(val value: String) : TextPart
    data class Bold(val content: TextPart) : TextPart
    data class Italic(val content: TextPart) : TextPart
    data class Code(val value: String) : TextPart
    data class CodeBlock(val value: String, val language: String? = null) : TextPart
    data class Link(val text: String, val url: String) : TextPart
    data class Mention(val userId: String, val displayName: String? = null) : TextPart
    data class Spoiler(val content: TextPart) : TextPart
    data class Strikethrough(val content: TextPart) : TextPart
    data class Underline(val content: TextPart) : TextPart
    data class Quote(val content: TextPart) : TextPart
    data class Composite(val parts: List<TextPart>) : TextPart
}
