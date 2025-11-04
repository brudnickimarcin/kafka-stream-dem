package com.example.kafkastreamdemo

object AppConfig {
    val bootstrapServers: String = System.getProperty("kafka.bootstrap")
        ?: System.getenv("KAFKA_BOOTSTRAP") ?: "localhost:9092"
    val appId: String = System.getProperty("kafka.app.id")
        ?: System.getenv("KAFKA_APP_ID") ?: "kafka-stream-demo-kotlin"
    val inputTopic: String = System.getProperty("kafka.input.topic")
        ?: System.getenv("KAFKA_INPUT_TOPIC") ?: "input-topic"
    val outputTopic: String = System.getProperty("kafka.output.topic")
        ?: System.getenv("KAFKA_OUTPUT_TOPIC") ?: "output-topic"
}
