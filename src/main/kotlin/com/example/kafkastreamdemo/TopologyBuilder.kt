package com.example.kafkastreamdemo

import org.apache.kafka.common.serialization.Serdes
import org.apache.kafka.streams.StreamsBuilder
import org.apache.kafka.streams.Topology
import org.apache.kafka.streams.kstream.Consumed
import org.apache.kafka.streams.kstream.Produced

object TopologyBuilder {
    fun build(): Topology {
        val builder = StreamsBuilder()
        val input = builder.stream(
            AppConfig.inputTopic,
            Consumed.with(Serdes.String(), Serdes.String())
        )

        val processed = input.mapValues { value -> processor.SampleProcessor.process(value) }

        processed.to(AppConfig.outputTopic, Produced.with(Serdes.String(), Serdes.String()))
        return builder.build()
    }
}
