package ru.stazisstech.bot.dsl.builder

import ru.stazisstech.bot.dsl.model.Attachment
import ru.stazisstech.bot.dsl.model.AttachmentSource
import ru.stazisstech.bot.dsl.model.ButtonLayout
import ru.stazisstech.bot.dsl.model.LayoutType
import ru.stazisstech.bot.dsl.model.Message
import ru.stazisstech.bot.dsl.model.MessageContent

@BotDslMarker
open class MessageBuilder {
    protected var content: MessageContent = MessageContent.Plain("")
    protected var buttons: ButtonLayout? = null
    protected val attachments = mutableListOf<Attachment>()

    fun text(value: String) {
        content = MessageContent.Plain(value)
    }

    fun text(block: TextBuilder.() -> Unit) {
        content = MessageContent.Rich(TextBuilder().apply(block).build())
    }

    fun parts(vararg sections: String) {
        content = MessageContent.MultiPart(sections.map { MessageContent.Plain(it) })
    }

    fun buttons(type: LayoutType = LayoutType.INLINE, block: ButtonLayoutBuilder.() -> Unit) {
        buttons = ButtonLayoutBuilder(type).apply(block).build()
    }

    fun file(source: AttachmentSource, filename: String? = null, caption: String? = null) {
        attachments += Attachment.File(source, filename, caption?.let { MessageContent.Plain(it) })
    }

    fun file(file: java.io.File, caption: String? = null) {
        file(AttachmentSource.JavaFile(file), file.name, caption)
    }

    fun image(source: AttachmentSource, caption: String? = null) {
        attachments += Attachment.Image(source, caption?.let { MessageContent.Plain(it) })
    }

    open fun build(): Message = Message(content, buttons, attachments.toList())
}
