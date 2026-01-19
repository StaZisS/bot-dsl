# Bot DSL

Kotlin DSL for building Telegram bot messages with a clean, type-safe API.

## Installation

### GitHub Packages

Add the repository and dependencies to your `build.gradle.kts`:

```kotlin
repositories {
    mavenCentral()
    maven {
        url = uri("https://maven.pkg.github.com/StaZisS/bot-dsl")
        credentials {
            username = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_USERNAME")
            password = project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
        }
    }
}

dependencies {
    // Core DSL (platform-agnostic)
    implementation("ru.stazisstech.bot.dsl:bot-dsl-core:0.1.0")

    // Telegram implementation
    implementation("ru.stazisstech.bot.dsl:bot-dsl-telegram:0.1.0")
}
```

> **Note:** GitHub Packages requires authentication. Create a [Personal Access Token](https://github.com/settings/tokens) with `read:packages` scope.

## Usage

### Basic Message

```kotlin
import ru.stazisstech.bot.dsl.builder.message

val msg = message {
    text("Hello, World!")
}
```

### Rich Text Formatting

```kotlin
import ru.stazisstech.bot.dsl.builder.message

val msg = message {
    text {
        +"Welcome to "
        bold("Bot DSL")
        +"!"
        newline()
        italic("Type-safe message building")
        newline()
        code("inline code")
        newline()
        link("GitHub", "https://github.com/StaZisS/bot-dsl")
    }
}
```

### Buttons

```kotlin
import ru.stazisstech.bot.dsl.builder.message
import ru.stazisstech.bot.dsl.model.LayoutType

val msg = message {
    text("Choose an option:")

    buttons {
        row {
            action("Click me", "btn_click")
            action("With payload", "btn_action", payload = "data123")
        }
        row {
            link("Visit site", "https://example.com")
        }
    }
}
```

### Telegram Integration

```kotlin
import ru.stazisstech.bot.dsl.telegram.TelegramRenderer
import ru.stazisstech.bot.dsl.telegram.send
import ru.stazisstech.bot.dsl.builder.message

val renderer = TelegramRenderer()

val msg = message {
    text {
        bold("Order confirmed!")
        newline()
        +"Order #12345"
    }
    buttons {
        row {
            action("View details", "order_view", payload = "12345")
        }
    }
}

val telegramMessage = renderer.render(msg)
bot.send(telegramMessage.withChatId(chatId))
```

### File Attachments

```kotlin
import ru.stazisstech.bot.dsl.builder.message
import ru.stazisstech.bot.dsl.model.AttachmentSource
import java.io.File

val msg = message {
    text("Here's your report:")
    file(File("report.pdf"), caption = "Monthly report")
    // or
    image(AttachmentSource.Url("https://example.com/image.png"))
}
```

## Text Formatting Features

| Method | Description |
|--------|-------------|
| `text(value)` | Plain text |
| `bold(value)` | **Bold text** |
| `italic(value)` | *Italic text* |
| `code(value)` | `Inline code` |
| `codeBlock(value, language?)` | Code block with optional syntax highlighting |
| `link(text, url)` | Hyperlink |
| `mention(userId, displayName?)` | User mention |
| `spoiler(value)` | Spoiler text |
| `strikethrough(value)` | ~~Strikethrough~~ |
| `underline(value)` | Underlined text |
| `quote(value)` | Block quote |
| `newline()` / `br()` | Line break |
| `+""` | Append plain text (operator) |

## Modules

- **bot-dsl-core** — Platform-agnostic DSL models and builders
- **bot-dsl-telegram** — Telegram-specific renderer and sender (depends on [kotlin-telegram-bot](https://github.com/kotlin-telegram-bot/kotlin-telegram-bot))

## License

MIT License
