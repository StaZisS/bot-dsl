package ru.staziss_tech.bot.dsl.telegram

import ru.staziss_tech.bot.dsl.model.Attachment
import ru.staziss_tech.bot.dsl.model.AttachmentSource
import ru.staziss_tech.bot.dsl.model.Button
import ru.staziss_tech.bot.dsl.model.ButtonLayout
import ru.staziss_tech.bot.dsl.model.LayoutType
import ru.staziss_tech.bot.dsl.model.Message
import ru.staziss_tech.bot.dsl.model.MessageContent
import ru.staziss_tech.bot.dsl.model.TextPart
import ru.staziss_tech.bot.dsl.render.MessageRenderer
import ru.staziss_tech.bot.dsl.render.PlatformConstraints
import ru.staziss_tech.bot.dsl.render.TextFormatFeature

class TelegramRenderer : MessageRenderer<TelegramMessage> {

    override val constraints = PlatformConstraints(
        maxTextLength = 4096,
        maxCaptionLength = 1024,
        maxButtonsPerRow = 8,
        maxRows = 100,
        supportedFormats = TextFormatFeature.entries.toSet()
    )

    override fun render(message: Message): TelegramMessage {
        val text = renderContent(message.content)
        val content = message.content
        val textParts = if (content is MessageContent.MultiPart) {
            content.sections.map { renderContent(it) }
        } else null

        return TelegramMessage(
            text = text,
            textParts = textParts,
            replyMarkup = message.buttons?.let { renderButtons(it) },
            documents = message.attachments.mapNotNull { renderAttachment(it) }
        )
    }

    private fun renderContent(content: MessageContent): String = when (content) {
        is MessageContent.Plain -> escapeHtml(content.text)
        is MessageContent.Rich -> content.parts.joinToString("") { renderPart(it) }
        is MessageContent.MultiPart -> content.sections.joinToString("\n\n") { renderContent(it) }
    }

    private fun renderPart(part: TextPart): String = when (part) {
        is TextPart.Text -> escapeHtml(part.value)
        is TextPart.Bold -> "<b>${renderPart(part.content)}</b>"
        is TextPart.Italic -> "<i>${renderPart(part.content)}</i>"
        is TextPart.Code -> "<code>${escapeHtml(part.value)}</code>"
        is TextPart.CodeBlock -> {
            val lang = part.language?.let { " class=\"language-$it\"" } ?: ""
            "<pre$lang>${escapeHtml(part.value)}</pre>"
        }
        is TextPart.Link -> "<a href=\"${escapeHtml(part.url)}\">${escapeHtml(part.text)}</a>"
        is TextPart.Mention -> "<a href=\"tg://user?id=${part.userId}\">${escapeHtml(part.displayName ?: part.userId)}</a>"
        is TextPart.Spoiler -> "<tg-spoiler>${renderPart(part.content)}</tg-spoiler>"
        is TextPart.Strikethrough -> "<s>${renderPart(part.content)}</s>"
        is TextPart.Underline -> "<u>${renderPart(part.content)}</u>"
        is TextPart.Quote -> "<blockquote>${renderPart(part.content)}</blockquote>"
        is TextPart.Composite -> part.parts.joinToString("") { renderPart(it) }
    }

    private fun renderButtons(layout: ButtonLayout): TelegramMarkup = when (layout.type) {
        LayoutType.INLINE -> TelegramMarkup.inlineKeyboard(
            layout.rows.map { row ->
                row.buttons.map { button ->
                    when (button) {
                        is Button.Action -> TelegramMarkup.InlineButton.callback(
                            button.label,
                            buildCallbackData(button)
                        )
                        is Button.Link -> TelegramMarkup.InlineButton.url(button.label, button.url)
                    }
                }
            }
        )
        LayoutType.REPLY -> TelegramMarkup.replyKeyboard(
            layout.rows.map { row -> row.buttons.map { it.label } }
        )
    }

    private fun buildCallbackData(button: Button.Action): String =
        button.payload?.let { "${button.id}:$it" } ?: button.id

    private fun renderAttachment(attachment: Attachment): TelegramFile? = when (attachment) {
        is Attachment.File -> attachment.source.toTelegramFile()
        is Attachment.Image -> attachment.source.toTelegramFile()
    }

    private fun AttachmentSource.toTelegramFile(): TelegramFile = when (this) {
        is AttachmentSource.Bytes -> TelegramFile.fromBytes(data, filename)
        is AttachmentSource.Path -> TelegramFile.fromFile(java.io.File(path))
        is AttachmentSource.Url -> TelegramFile.fromUrl(url)
        is AttachmentSource.JavaFile -> TelegramFile.fromFile(file)
    }

    private fun escapeHtml(text: String): String = text
        .replace("&", "&amp;")
        .replace("<", "&lt;")
        .replace(">", "&gt;")
}
