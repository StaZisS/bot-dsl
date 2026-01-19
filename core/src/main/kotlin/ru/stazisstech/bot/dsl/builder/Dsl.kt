package ru.stazisstech.bot.dsl.builder

import ru.stazisstech.bot.dsl.model.Message

@DslMarker
annotation class BotDslMarker

fun message(block: MessageBuilder.() -> Unit): Message =
    MessageBuilder().apply(block).build()
