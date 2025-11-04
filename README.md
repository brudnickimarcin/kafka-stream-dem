# Kafka Streams Demo (Kotlin + Gradle)

This project is a small Kafka Streams demo written in Kotlin and using Gradle Kotlin DSL.

Quick start (macOS zsh):

1. From project root generate Gradle wrapper (if you don't have Gradle installed):

```bash
gradle wrapper --gradle-version 8.6
```

This will create `gradle/wrapper/gradle-wrapper.jar` and complete the wrapper.

2. Build & run using the wrapper:

```bash
./gradlew clean build
./gradlew run
```

3. Or start Kafka locally and run the app:

```bash
./scripts/start-local.sh
```

Notes:
- Kotlin sources: `src/main/kotlin`
- Main class: `com.example.kafkastreamdemo.KafkaStreamsAppKt`
- Configure Kafka via `src/main/resources/application.properties` or env vars like `KAFKA_BOOTSTRAP`.
