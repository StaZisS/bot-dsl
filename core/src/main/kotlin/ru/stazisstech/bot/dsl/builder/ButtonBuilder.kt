package ru.stazisstech.bot.dsl.builder

import ru.stazisstech.bot.dsl.model.Button
import ru.stazisstech.bot.dsl.model.ButtonLayout
import ru.stazisstech.bot.dsl.model.ButtonRow
import ru.stazisstech.bot.dsl.model.ButtonStyle
import ru.stazisstech.bot.dsl.model.LayoutType

@BotDslMarker
class ButtonLayoutBuilder(private val type: LayoutType) {
    private val rows = mutableListOf<ButtonRow>()

    fun row(block: ButtonRowBuilder.() -> Unit) {
        rows += ButtonRowBuilder().apply(block).build()
    }

    fun build(): ButtonLayout = ButtonLayout(rows, type)
}

@BotDslMarker
open class ButtonRowBuilder {
    protected val buttons = mutableListOf<Button>()

    fun action(
        label: String,
        id: String,
        payload: String? = null,
        style: ButtonStyle = ButtonStyle.DEFAULT
    ) {
        buttons += Button.Action(label, id, payload, style)
    }

    fun link(label: String, url: String) {
        buttons += Button.Link(label, url)
    }

    fun add(button: Button) {
        buttons += button
    }

    open fun build(): ButtonRow = ButtonRow(buttons.toList())
}
