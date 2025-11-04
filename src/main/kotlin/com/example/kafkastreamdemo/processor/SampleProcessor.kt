package com.example.kafkastreamdemo.processor

object SampleProcessor {
    fun process(value: String?): String {
        if (value == null) return ""
        return value.trim().uppercase()
    }
}
