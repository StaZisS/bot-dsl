# Bot DSL

Kotlin DSL for building Telegram bot messages with a clean, type-safe API.

## Installation

### Gradle (Kotlin DSL)

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.YOUR_GITHUB_USERNAME:bot-dsl-telegram:0.1.0")
}
```

### Gradle (Groovy)

```groovy
dependencies {
    implementation 'io.github.YOUR_GITHUB_USERNAME:bot-dsl-telegram:0.1.0'
}
```

## Usage

```kotlin
import com.uniteconomics.bot.dsl.telegram.*

val msg = message {
    text {
        line("Hello, World!")
        bold("This is bold text")
    }

    buttons {
        row {
            button("Click me") { callback = "action:click" }
        }
    }
}

// Send with TelegramSender
sender.send(chatId, msg)
```

## Modules

- **bot-dsl-core** - Platform-agnostic DSL models and builders
- **bot-dsl-telegram** - Telegram-specific implementations (depends on kotlin-telegram-bot)

## Building

```bash
./gradlew build
```

## Publishing

### To Local Maven

```bash
./gradlew publishToMavenLocal
```

### To Maven Central

1. Configure credentials in `~/.gradle/gradle.properties`:

```properties
signing.keyId=YOUR_KEY_ID
signing.password=YOUR_KEY_PASSWORD
signing.secretKeyRingFile=/path/to/.gnupg/secring.gpg

ossrhUsername=YOUR_SONATYPE_USERNAME
ossrhPassword=YOUR_SONATYPE_PASSWORD
```

2. Publish:

```bash
./gradlew publishAllPublicationsToSonatypeRepository
```

## License

MIT License
