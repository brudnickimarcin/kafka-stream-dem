plugins {
    kotlin("jvm") version "1.9.10"
    application
}

group = "com.example"
version = "0.1.0"

application {
    mainClass.set("com.example.kafkastreamdemo.KafkaStreamsAppKt")
}

repositories {
    mavenCentral()
}

val kafkaStreamsVersion: String by project

dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.apache.kafka:kafka-streams:${kafkaStreamsVersion}")
    testImplementation("org.jetbrains.kotlin:kotlin-test")
    testImplementation("org.junit.jupiter:junit-jupiter:5.9.3")
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    kotlinOptions.jvmTarget = "11"
}

tasks.test {
    useJUnitPlatform()
}
