package ru.staziss_tech.bot.dsl.telegram

import com.github.kotlintelegrambot.entities.TelegramFile as TgFile

data class TelegramFile(val native: TgFile) {
    companion object {
        fun fromFile(file: java.io.File) = TelegramFile(TgFile.ByFile(file))
        fun fromUrl(url: String) = TelegramFile(TgFile.ByUrl(url))
        fun fromFileId(fileId: String) = TelegramFile(TgFile.ByFileId(fileId))
        fun fromBytes(bytes: ByteArray, filename: String? = null) =
            TelegramFile(TgFile.ByByteArray(bytes, filename))
    }
}
