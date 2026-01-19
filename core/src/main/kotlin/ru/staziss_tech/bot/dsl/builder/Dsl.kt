package ru.staziss_tech.bot.dsl.builder

import ru.staziss_tech.bot.dsl.model.Message

@DslMarker
annotation class BotDslMarker

fun message(block: MessageBuilder.() -> Unit): Message =
    MessageBuilder().apply(block).build()
