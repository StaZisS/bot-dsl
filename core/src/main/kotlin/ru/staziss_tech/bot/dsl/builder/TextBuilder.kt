package ru.staziss_tech.bot.dsl.builder

import ru.staziss_tech.bot.dsl.model.TextPart

@BotDslMarker
class TextBuilder {
    private val parts = mutableListOf<TextPart>()

    operator fun String.unaryPlus() {
        parts += TextPart.Text(this)
    }

    fun text(value: String) {
        parts += TextPart.Text(value)
    }

    fun bold(value: String) {
        parts += TextPart.Bold(TextPart.Text(value))
    }

    fun bold(block: TextBuilder.() -> Unit) {
        parts += TextPart.Bold(TextBuilder().apply(block).composite())
    }

    fun italic(value: String) {
        parts += TextPart.Italic(TextPart.Text(value))
    }

    fun italic(block: TextBuilder.() -> Unit) {
        parts += TextPart.Italic(TextBuilder().apply(block).composite())
    }

    fun code(value: String) {
        parts += TextPart.Code(value)
    }

    fun codeBlock(value: String, language: String? = null) {
        parts += TextPart.CodeBlock(value, language)
    }

    fun link(text: String, url: String) {
        parts += TextPart.Link(text, url)
    }

    fun mention(userId: String, displayName: String? = null) {
        parts += TextPart.Mention(userId, displayName)
    }

    fun spoiler(value: String) {
        parts += TextPart.Spoiler(TextPart.Text(value))
    }

    fun spoiler(block: TextBuilder.() -> Unit) {
        parts += TextPart.Spoiler(TextBuilder().apply(block).composite())
    }

    fun strikethrough(value: String) {
        parts += TextPart.Strikethrough(TextPart.Text(value))
    }

    fun underline(value: String) {
        parts += TextPart.Underline(TextPart.Text(value))
    }

    fun quote(value: String) {
        parts += TextPart.Quote(TextPart.Text(value))
    }

    fun newline() {
        parts += TextPart.Text("\n")
    }

    fun br() = newline()

    fun build(): List<TextPart> = parts.toList()

    internal fun composite(): TextPart = when (parts.size) {
        0 -> TextPart.Text("")
        1 -> parts.first()
        else -> TextPart.Composite(parts.toList())
    }
}
