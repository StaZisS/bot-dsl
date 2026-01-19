package ru.staziss_tech.bot.dsl.model

sealed interface Attachment {
    val caption: MessageContent?

    data class File(
        val source: AttachmentSource,
        val filename: String? = null,
        override val caption: MessageContent? = null
    ) : Attachment

    data class Image(
        val source: AttachmentSource,
        override val caption: MessageContent? = null
    ) : Attachment
}

sealed interface AttachmentSource {
    data class Bytes(val data: ByteArray, val filename: String) : AttachmentSource {
        override fun equals(other: Any?) = other is Bytes && data.contentEquals(other.data) && filename == other.filename
        override fun hashCode() = 31 * data.contentHashCode() + filename.hashCode()
    }
    data class Path(val path: String) : AttachmentSource
    data class Url(val url: String) : AttachmentSource
    data class JavaFile(val file: java.io.File) : AttachmentSource
}
