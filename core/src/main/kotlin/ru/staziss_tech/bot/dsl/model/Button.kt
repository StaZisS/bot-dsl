package ru.staziss_tech.bot.dsl.model

sealed interface Button {
    val label: String

    data class Action(
        override val label: String,
        val id: String,
        val payload: String? = null,
        val style: ButtonStyle = ButtonStyle.DEFAULT
    ) : Button

    data class Link(
        override val label: String,
        val url: String
    ) : Button
}

enum class ButtonStyle { DEFAULT, PRIMARY, SUCCESS, DANGER, SECONDARY }

data class ButtonLayout(
    val rows: List<ButtonRow>,
    val type: LayoutType = LayoutType.INLINE
)

data class ButtonRow(val buttons: List<Button>)

enum class LayoutType { INLINE, REPLY }
