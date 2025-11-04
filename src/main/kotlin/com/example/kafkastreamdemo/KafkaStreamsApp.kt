package com.example.kafkastreamdemo

import org.apache.kafka.streams.KafkaStreams
import org.apache.kafka.streams.StreamsConfig
import java.util.Properties

fun main() {
    val props = Properties().apply {
        put(StreamsConfig.APPLICATION_ID_CONFIG, AppConfig.appId)
        put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, AppConfig.bootstrapServers)
        put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, "org.apache.kafka.common.serialization.Serdes\$StringSerde")
        put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, "org.apache.kafka.common.serialization.Serdes\$StringSerde")
    }

    val topology = TopologyBuilder.build()
    val streams = KafkaStreams(topology, props)
    streams.start()
    Runtime.getRuntime().addShutdownHook(Thread { streams.close() })
    println("Kafka Streams started (appId=${AppConfig.appId})")
}
